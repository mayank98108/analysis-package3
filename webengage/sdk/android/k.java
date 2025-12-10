package com.webengage.sdk.android;

import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/* loaded from: classes4.dex */
public class k {
    public static Animation a(String str, Animation.AnimationListener animationListener, long j6) {
        AlphaAnimation alphaAnimation;
        Animation animation;
        if ("TOP_IN".equals(str)) {
            animation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, -1.0f, 2, 0.0f);
        } else if ("TOP_OUT".equals(str)) {
            animation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, 0.0f, 2, -1.0f);
        } else if ("BOTTOM_IN".equals(str)) {
            animation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, 1.0f, 2, 0.0f);
        } else if ("BOTTOM_OUT".equals(str)) {
            animation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, 0.0f, 2, 1.0f);
        } else if ("LEFT_IN".equals(str)) {
            animation = new TranslateAnimation(2, -1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        } else if ("LEFT_OUT".equals(str)) {
            animation = new TranslateAnimation(2, 0.0f, 2, -1.0f, 2, 0.0f, 2, 0.0f);
        } else if ("RIGHT_IN".equals(str)) {
            animation = new TranslateAnimation(2, 1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        } else if ("RIGHT_OUT".equals(str)) {
            animation = new TranslateAnimation(2, 0.0f, 2, 1.0f, 2, 0.0f, 2, 0.0f);
        } else {
            if ("FADE_IN".equals(str)) {
                alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            } else {
                if (!"FADE_OUT".equals(str)) {
                    return null;
                }
                alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            }
            animation = alphaAnimation;
        }
        animation.setDuration(j6);
        animation.setAnimationListener(animationListener);
        return animation;
    }
}
