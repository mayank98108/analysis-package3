package com.webengage.sdk.android;

import com.webengage.sdk.android.utils.Gender;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
class h4 implements v3<User> {

    /* renamed from: a, reason: collision with root package name */
    private int f19954a;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f19955b;

    public h4(int i, Object... objArr) {
        this.f19954a = i;
        this.f19955b = objArr;
    }

    public void a(User user) {
        Object obj;
        try {
            switch (this.f19954a) {
                case 0:
                    Object[] objArr = this.f19955b;
                    if (objArr != null && objArr.length > 0) {
                        user.setUserProfile((UserProfile) objArr[0]);
                        break;
                    }
                    break;
                case 1:
                    Object[] objArr2 = this.f19955b;
                    if (objArr2 != null && objArr2.length > 0) {
                        user.setEmail((String) objArr2[0]);
                        break;
                    }
                    break;
                case 2:
                    Object[] objArr3 = this.f19955b;
                    if (objArr3 != null && objArr3.length > 0) {
                        user.setHashedEmail((String) objArr3[0]);
                        break;
                    }
                    break;
                case 3:
                    Object[] objArr4 = this.f19955b;
                    if (objArr4 != null && objArr4.length > 2) {
                        user.setBirthDate((Integer) objArr4[0], (Integer) objArr4[1], (Integer) objArr4[2]);
                        break;
                    }
                    break;
                case 4:
                    Object[] objArr5 = this.f19955b;
                    if (objArr5 != null && objArr5.length > 0) {
                        user.setBirthDate((String) objArr5[0]);
                        break;
                    }
                    break;
                case 5:
                    Object[] objArr6 = this.f19955b;
                    if (objArr6 != null && objArr6.length > 0) {
                        user.setPhoneNumber((String) objArr6[0]);
                        break;
                    }
                    break;
                case 6:
                    Object[] objArr7 = this.f19955b;
                    if (objArr7 != null && objArr7.length > 0) {
                        user.setHashedPhoneNumber((String) objArr7[0]);
                        break;
                    }
                    break;
                case 7:
                    Object[] objArr8 = this.f19955b;
                    if (objArr8 != null && objArr8.length > 0) {
                        user.setFirstName((String) objArr8[0]);
                        break;
                    }
                    break;
                case 8:
                    Object[] objArr9 = this.f19955b;
                    if (objArr9 != null && objArr9.length > 0) {
                        user.setLastName((String) objArr9[0]);
                        break;
                    }
                    break;
                case 9:
                    Object[] objArr10 = this.f19955b;
                    if (objArr10 != null && objArr10.length > 0) {
                        user.setGender((Gender) objArr10[0]);
                        break;
                    }
                    break;
                case 10:
                    Object[] objArr11 = this.f19955b;
                    if (objArr11 != null && objArr11.length > 0) {
                        user.setCompany((String) objArr11[0]);
                        break;
                    }
                    break;
                case 13:
                    Object[] objArr12 = this.f19955b;
                    if (objArr12 != null && objArr12.length > 1) {
                        user.setAttribute((String) objArr12[0], (Date) objArr12[1]);
                        break;
                    }
                    break;
                case 14:
                    Object[] objArr13 = this.f19955b;
                    if (objArr13 != null && objArr13.length > 1) {
                        user.setAttribute((String) objArr13[0], (List<? extends Object>) objArr13[1]);
                        break;
                    }
                    break;
                case 15:
                    Object[] objArr14 = this.f19955b;
                    if (objArr14 != null && objArr14.length > 0) {
                        user.setAttributes((Map) objArr14[0]);
                        break;
                    }
                    break;
                case 16:
                    Object[] objArr15 = this.f19955b;
                    if (objArr15 != null && objArr15.length > 1) {
                        user.setAttribute((String) objArr15[0], (String) objArr15[1]);
                        break;
                    }
                    break;
                case 17:
                    Object[] objArr16 = this.f19955b;
                    if (objArr16 != null && objArr16.length > 1) {
                        user.setAttribute((String) objArr16[0], (Boolean) objArr16[1]);
                        break;
                    }
                    break;
                case 19:
                    Object[] objArr17 = this.f19955b;
                    if (objArr17 != null && objArr17.length > 0) {
                        user.deleteAttribute((String) objArr17[0]);
                        break;
                    }
                    break;
                case 20:
                    Object[] objArr18 = this.f19955b;
                    if (objArr18 != null && objArr18.length > 0) {
                        user.deleteAttributes((List) objArr18[0]);
                        break;
                    }
                    break;
                case 21:
                    Object[] objArr19 = this.f19955b;
                    if (objArr19 != null && objArr19.length > 0) {
                        user.login((String) objArr19[0]);
                        break;
                    }
                    break;
                case 22:
                    user.logout();
                    break;
                case 23:
                    Object[] objArr20 = this.f19955b;
                    if (objArr20 != null && objArr20.length > 1) {
                        user.setOptIn((Channel) objArr20[0], ((Boolean) objArr20[1]).booleanValue());
                        break;
                    }
                    break;
                case 24:
                    Object[] objArr21 = this.f19955b;
                    if (objArr21 != null && objArr21.length > 1 && (obj = objArr21[0]) != null && objArr21[1] != null) {
                        user.setLocation(((Double) obj).doubleValue(), ((Double) this.f19955b[1]).doubleValue());
                        break;
                    }
                    break;
                case 25:
                    Object[] objArr22 = this.f19955b;
                    if (objArr22 != null && objArr22.length > 1) {
                        user.setAttribute((String) objArr22[0], (Number) objArr22[1]);
                        break;
                    }
                    break;
                case 26:
                    Object[] objArr23 = this.f19955b;
                    if (objArr23 != null && objArr23.length > 0) {
                        user.setDevicePushOptIn(((Boolean) objArr23[0]).booleanValue());
                        break;
                    }
                    break;
            }
        } catch (Exception e6) {
            Logger.e("WebEngage", "Some error occurred while executing queued task of User: " + e6.toString());
        }
    }
}
