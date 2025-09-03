package org.studyeasy.SpringRestdemo.controller;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.studyeasy.SpringRestdemo.model.Account;
import org.studyeasy.SpringRestdemo.payloads.auths.AccountDTO;
import org.studyeasy.SpringRestdemo.payloads.auths.AccountViewDTO;
import org.studyeasy.SpringRestdemo.payloads.auths.AuthoritiesDTO;
import org.studyeasy.SpringRestdemo.payloads.auths.PasswordDTO;
import org.studyeasy.SpringRestdemo.payloads.auths.ProfileDTO;
import org.studyeasy.SpringRestdemo.payloads.auths.TokenDTO;
import org.studyeasy.SpringRestdemo.payloads.auths.UserLoginDTO;
import org.studyeasy.SpringRestdemo.service.AccountService;
import org.studyeasy.SpringRestdemo.service.TokenService;
import org.studyeasy.SpringRestdemo.util.constants.AccountError;
import org.studyeasy.SpringRestdemo.util.constants.AccountSuccess;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "http://localhost:3000", maxAge = 3600)
@Tag(name = "Auth Controller", description = "Controller for Account management")
@Slf4j
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AccountService accountService;

    

    @PostMapping("/token")
    @ResponseBody
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<TokenDTO> token(@Valid@RequestBody UserLoginDTO userLogin) throws AuthenticationException {
        try {
            Authentication authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(userLogin.getEmail(), userLogin.getPassword()));
            return ResponseEntity.ok(new TokenDTO(tokenService.generateToken(authentication)));
        } catch (Exception e) {
           log.debug(AccountError.TOKEN_GENERATION_ERROR.toString() + ": "+e.getMessage());
           return new ResponseEntity<>(new TokenDTO(null), HttpStatus.BAD_REQUEST);
        }

    }

    @PostMapping(value="/users/add",produces="application/json")
    @Operation(summary="Add a new User")
    @ResponseStatus(HttpStatus.CREATED)
    @ApiResponse(responseCode = "400",description="please enter a valid email and password between length of 6 and 20")
    @ApiResponse(responseCode = "200",description="Account created")
   // @SecurityRequirement(name="studyeasy-demo-api")
    public ResponseEntity<String> addUser(@Valid@RequestBody AccountDTO accountDTO){
        try {
            Account account=new Account();
            account.setEmail(accountDTO.getEmail());
            account.setPassword(accountDTO.getPassword());
            accountService.save(account);
            return ResponseEntity.ok(AccountSuccess.ACCOUNT_ADDED.toString());
        } catch (Exception e) {
            log.debug(AccountError.ADD_ACCOUNT_ERROR.toString()+": "+e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }

    @GetMapping(value="/users",produces="application/json")
    @ApiResponse(responseCode = "200",description="list of users")
    @ApiResponse(responseCode = "401",description="Please check access token")
    @ApiResponse(responseCode = "403",description="Token Error")
    @Operation(summary="List of users")
    @SecurityRequirement(name="studyeasy-demo-api")
   public List<AccountViewDTO> users(){
    List<AccountViewDTO> accounts=new ArrayList<>();
    for(Account account:accountService.findall()){
        accounts.add(new AccountViewDTO(account.getId(), account.getEmail(),account.getAuthorities()));
    }
    return accounts;
   }

   @PutMapping(value="/users/{user_id}/update-authorities",produces="application/json",consumes="application/json")
   @ApiResponse(responseCode = "200",description="User authority update")
   @ApiResponse(responseCode = "401",description="Please check access token")
   @ApiResponse(responseCode = "400",description="Invalid User ID")
   @ApiResponse(responseCode = "403",description="Token Error")
   @Operation(summary="User authority update")
   @SecurityRequirement(name="studyeasy-demo-api")
  public ResponseEntity<AccountViewDTO> update_auth(@Valid @RequestBody AuthoritiesDTO authoritiesDTO,@PathVariable long user_id){
   
   Optional<Account> optionalAccount=accountService.findByID(user_id);
   if(optionalAccount.isPresent()){
       Account account=optionalAccount.get();
       account.setAuthorities(authoritiesDTO.getAuthorities());
       accountService.save(account);
       AccountViewDTO accountViewDTO=new AccountViewDTO(account.getId(), account.getEmail(), account.getAuthorities());
       return ResponseEntity.ok(accountViewDTO);
   }
  
   return new ResponseEntity<AccountViewDTO>(new AccountViewDTO(), HttpStatus.BAD_REQUEST);
   }


   @GetMapping(value="/profile",produces="application/json")
    @ApiResponse(responseCode = "200",description="Profile Api")
    @ApiResponse(responseCode = "401",description="Please check access token")
    @ApiResponse(responseCode = "403",description="Token Error")
    @Operation(summary="Profile Api")
    @SecurityRequirement(name="studyeasy-demo-api")
   public ProfileDTO profile(Authentication authentication){
    String email=authentication.getName();
    Optional<Account> optionalAccount=accountService.findByEmail(email);
    
        Account account=optionalAccount.get();
        ProfileDTO profileDTO=new ProfileDTO(account.getId(),account.getEmail(),account.getAuthorities());
        return profileDTO;
   
    }

    @PutMapping(value="/profile/update-password",produces="application/json",consumes="application/json")
    @ApiResponse(responseCode = "200",description="Profile password update")
    @ApiResponse(responseCode = "401",description="Please check access token")
    @ApiResponse(responseCode = "403",description="Token Error")
    @Operation(summary="Profile password update")
    @SecurityRequirement(name="studyeasy-demo-api")
   public AccountViewDTO update_password(@Valid @RequestBody PasswordDTO passwordDTO,Authentication authentication){
    String email=authentication.getName();
    Optional<Account> optionalAccount=accountService.findByEmail(email);
    
        Account account=optionalAccount.get();
        account.setPassword(passwordDTO.getPassword());
        accountService.save(account);
        AccountViewDTO accountViewDTO=new AccountViewDTO(account.getId(), account.getEmail(), account.getAuthorities());
        return accountViewDTO;
    
    }

    @DeleteMapping(value="/profile/delete")
    @ApiResponse(responseCode = "200",description="Delete Profile")
    @ApiResponse(responseCode = "401",description="Please check access token")
    @ApiResponse(responseCode = "403",description="Token Error")
    @Operation(summary="Delete Profile")
    @SecurityRequirement(name="studyeasy-demo-api")
   public ResponseEntity<String> delete(Authentication authentication){
    String email=authentication.getName();
    Optional<Account> optionalAccount=accountService.findByEmail(email);
    
        if(optionalAccount.isPresent()){
            accountService.deleteByID(optionalAccount.get().getId());
            return ResponseEntity.ok("Account Deleted");
        }
    return new ResponseEntity<String>("Bad Request",HttpStatus.BAD_REQUEST);
    }
}
