package org.studyeasy.SpringRestdemo.util.constants;

public enum Authority {
    READ,
    WRITE,
    UPDATE,
    USER, //can update delete self objects, read anything
    ADMIN  // can read update delete any object
}
