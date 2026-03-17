package com.jieehd.villain.toolkit.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.io.UnsupportedEncodingException;

public class MD5hash {
	public static String sha256(String s) {
	    try {
	        MessageDigest digest = MessageDigest.getInstance("SHA-256");
	        digest.update(s.getBytes("UTF-8"));
	        byte messageDigest[] = digest.digest();

	        StringBuilder hexString = new StringBuilder();
	        for (int i = 0; i < messageDigest.length; i++) {
	            String hex = Integer.toHexString(0xFF & messageDigest[i]);
	            if (hex.length() == 1) hexString.append('0');
	            hexString.append(hex);
	        }
	        return hexString.toString();

	    } catch (NoSuchAlgorithmException e) {
	        e.printStackTrace();
	    } catch (UnsupportedEncodingException e) {
	        e.printStackTrace();
	    }
	    return "";
	}
}
