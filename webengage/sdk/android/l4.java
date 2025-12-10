package com.webengage.sdk.android;

import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

@RequiresApi(api = 23)
/* loaded from: classes4.dex */
public class l4 {

    /* renamed from: d, reason: collision with root package name */
    private static l4 f20025d;

    /* renamed from: a, reason: collision with root package name */
    private String f20026a = "we-wk-secret";

    /* renamed from: b, reason: collision with root package name */
    private String f20027b = "AndroidKeyStore";

    /* renamed from: c, reason: collision with root package name */
    private SecretKey f20028c = null;

    private l4() {
    }

    public static l4 c() {
        if (f20025d == null) {
            f20025d = new l4();
        }
        return f20025d;
    }

    @Nullable
    private SecretKey d() {
        KeyStore keyStore;
        SecretKey secretKey = this.f20028c;
        if (secretKey != null) {
            return secretKey;
        }
        try {
            keyStore = KeyStore.getInstance(this.f20027b);
            keyStore.load(null);
        } catch (Exception unused) {
        }
        if (!keyStore.containsAlias(this.f20026a)) {
            Logger.w("WebEngage", "Key not found in Keystore.");
            return null;
        }
        SecretKey secretKey2 = (SecretKey) keyStore.getKey(this.f20026a, null);
        this.f20028c = secretKey2;
        return secretKey2;
    }

    public void a() {
        try {
            KeyStore keyStore = KeyStore.getInstance(this.f20027b);
            keyStore.load(null);
            keyStore.deleteEntry(this.f20026a);
            this.f20028c = null;
        } catch (Exception e6) {
            Logger.w("WebEngage", "Unable to delete key " + e6);
        }
    }

    public void b() {
        try {
            if (e()) {
                return;
            }
            KeyStore.getInstance(this.f20027b).load(null);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", this.f20027b);
            keyGenerator.init(new KeyGenParameterSpec.Builder(this.f20026a, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(true).build());
            this.f20028c = keyGenerator.generateKey();
        } catch (Exception e6) {
            Logger.e("WebEngage", "Unable to create key " + e6);
        }
    }

    public boolean e() {
        try {
            KeyStore keyStore = KeyStore.getInstance(this.f20027b);
            keyStore.load(null);
            return keyStore.containsAlias(this.f20026a);
        } catch (Exception unused) {
            return false;
        }
    }

    @Nullable
    public byte[] a(byte[] bArr) {
        try {
            SecretKey d6 = d();
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            byte[] bArr2 = new byte[12];
            int length = bArr.length - 12;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, 12);
            System.arraycopy(bArr, 12, bArr3, 0, length);
            cipher.init(2, d6, new GCMParameterSpec(128, bArr2));
            return cipher.doFinal(bArr3);
        } catch (Exception unused) {
            return null;
        }
    }

    public byte[] b(byte[] bArr) {
        SecretKey d6 = d();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, d6);
        byte[] iv = cipher.getIV();
        byte[] doFinal = cipher.doFinal(bArr);
        byte[] bArr2 = new byte[doFinal.length + 12];
        System.arraycopy(iv, 0, bArr2, 0, 12);
        System.arraycopy(doFinal, 0, bArr2, 12, doFinal.length);
        return bArr2;
    }
}
