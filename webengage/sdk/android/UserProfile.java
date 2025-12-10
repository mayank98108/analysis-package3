package com.webengage.sdk.android;

import com.webengage.sdk.android.utils.Gender;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes4.dex */
public class UserProfile {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Object> f19540a;

    /* renamed from: b, reason: collision with root package name */
    private Map<String, Object> f19541b;

    public static class Builder {
        private Map<String, Object> locationData;
        private Map<String, Object> userData;

        public Builder() {
            this.userData = null;
            this.locationData = null;
            this.userData = new HashMap();
            this.locationData = new HashMap();
        }

        public UserProfile build() {
            return new UserProfile(this);
        }

        public Builder setBirthDate(Integer num, Integer num2, Integer num3) {
            try {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
                gregorianCalendar.clear();
                gregorianCalendar.set(num.intValue(), num2.intValue() - 1, num3.intValue());
                this.userData.put(g4.f19916f.toString(), gregorianCalendar.getTime());
            } catch (Exception unused) {
            }
            return this;
        }

        public Builder setCompany(String str) {
            this.userData.put(g4.f19918j.toString(), str);
            return this;
        }

        public Builder setEmail(String str) {
            this.userData.put(g4.f19914d.toString(), str);
            return this;
        }

        public Builder setFirstName(String str) {
            this.userData.put(g4.f19912b.toString(), str);
            return this;
        }

        public Builder setGender(Gender gender) {
            this.userData.put(g4.g.toString(), gender.toString());
            return this;
        }

        public Builder setHashedEmail(String str) {
            this.userData.put(g4.f19915e.toString(), str);
            return this;
        }

        public Builder setHashedPhoneNumber(String str) {
            this.userData.put(g4.i.toString(), str);
            return this;
        }

        public Builder setLastName(String str) {
            this.userData.put(g4.f19913c.toString(), str);
            return this;
        }

        public Builder setLocation(double d6, double d7) {
            this.locationData.put("latitude", Double.valueOf(d6));
            this.locationData.put("longitude", Double.valueOf(d7));
            return this;
        }

        public Builder setOptIn(Channel channel, boolean z) {
            this.userData.put(channel.toString(), Boolean.valueOf(z));
            return this;
        }

        public Builder setPhoneNumber(String str) {
            this.userData.put(g4.f19917h.toString(), str);
            return this;
        }

        public Builder setBirthDate(String str) {
            if (str != null && !str.isEmpty()) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                try {
                    this.userData.put(g4.f19916f.toString(), simpleDateFormat.parse(str));
                } catch (ParseException unused) {
                }
            }
            return this;
        }
    }

    private UserProfile(Builder builder) {
        this.f19540a = null;
        this.f19541b = null;
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : builder.userData.entrySet()) {
            if (entry.getValue() == null) {
                Logger.e("WebEngage", "Illegal Argument : " + ((String) entry.getKey()));
                Logger.e("WebEngage", "Rejecting attribute : " + ((String) entry.getKey()));
            } else {
                hashMap.put((String) entry.getKey(), entry.getValue());
            }
        }
        this.f19540a = hashMap;
        this.f19541b = builder.locationData;
    }

    public Map<String, Object> a() {
        return this.f19541b;
    }

    public Map<String, Object> b() {
        return this.f19540a;
    }
}
