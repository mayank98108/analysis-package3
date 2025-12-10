package com.webengage.sdk.android;

/* loaded from: classes4.dex */
public enum Channel {
    PUSH("push", g4.l.toString()),
    SMS("sms", g4.f19920m.toString()),
    EMAIL("email", g4.n.toString()),
    IN_APP("in_app", "opt_in_inapp"),
    WHATSAPP("whatsapp", g4.f19921o.toString()),
    VIBER("viber", g4.f19922p.toString());

    private String channel;
    private String userAttributesKey;

    Channel(String str, String str2) {
        this.channel = str;
        this.userAttributesKey = str2;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getUserAttributeKey() {
        return this.userAttributesKey;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.userAttributesKey;
    }
}
