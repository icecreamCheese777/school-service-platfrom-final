package com.hz.userservice.helper;

import com.hz.commonlibs.helper.StringHelper;

public class UserHelper {
    public static String createNewPwd(String password,String salt){
        return StringHelper.generateMD5(password+salt);
    }
}
