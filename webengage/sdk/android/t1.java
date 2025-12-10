package com.webengage.sdk.android;

import E1.C0261k;
import E1.C0262l;
import E1.C0266p;
import E1.InterfaceC0258h;
import E1.InterfaceC0259i;
import E1.InterfaceC0260j;
import N1.C0578m;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.Parcelable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.google.android.gms.common.internal.C0968q;
import com.google.android.gms.internal.identity.zzbi;
import com.google.android.gms.internal.identity.zzct;
import com.google.android.gms.internal.identity.zzek;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
class t1 extends r1 {

    /* renamed from: a, reason: collision with root package name */
    public Context f20121a;

    /* renamed from: b, reason: collision with root package name */
    InterfaceC0258h f20122b;

    /* renamed from: c, reason: collision with root package name */
    LocationRequest f20123c = null;

    /* renamed from: d, reason: collision with root package name */
    private InterfaceC0260j f20124d;

    public class a {

        /* renamed from: a, reason: collision with root package name */
        String f20125a;

        /* renamed from: b, reason: collision with root package name */
        Location f20126b;

        /* renamed from: c, reason: collision with root package name */
        int f20127c;

        public a(String str, Location location, int i) {
            this.f20125a = str;
            this.f20126b = location;
            this.f20127c = i;
        }

        public String a() {
            return this.f20125a;
        }

        public Location b() {
            return this.f20126b;
        }

        public int c() {
            return this.f20127c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.f20125a;
            if (str != null) {
                return str.equals(aVar.f20125a);
            }
            return false;
        }

        public int hashCode() {
            String str = this.f20125a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("GeoFenceTransition: {\n id: ");
            sb.append(this.f20125a);
            sb.append(", Location: ");
            sb.append(this.f20126b);
            sb.append(", Transition: ");
            return android.support.v4.media.b.c(sb, "\n}", this.f20127c);
        }
    }

    public t1(Context context) {
        this.f20121a = context.getApplicationContext();
        int i = C0266p.f420a;
        this.f20122b = new zzbi(context);
        this.f20124d = new zzct(context);
    }

    @Override // com.webengage.sdk.android.r1
    public Location a() {
        Location location;
        if (ContextCompat.checkSelfPermission(this.f20121a, "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(this.f20121a, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            Logger.d("WebEngage", "Location Permission not granted, hence not fetching lastKnownLocation");
            return null;
        }
        if (!n2.i()) {
            Logger.e("WebEngage", "Kindly update play-services-location API to 21.0.1 or higher to fetch the last known location.");
            return null;
        }
        try {
            location = (Location) C0578m.b(this.f20122b.getLastLocation(), CoroutineLiveDataKt.DEFAULT_TIMEOUT, TimeUnit.MILLISECONDS);
        } catch (Exception e6) {
            Logger.d("WebEngage", "Exception occurred while fetching last known location " + e6.toString());
        }
        if (location != null) {
            return location;
        }
        return null;
    }

    @Override // com.webengage.sdk.android.r1
    public void b() {
        if (!PendingIntentFactory.g(this.f20121a)) {
            Logger.d("WebEngage", "Location pending intent does not exists, no need to unregister");
        } else if (n2.i()) {
            Logger.d("WebEngage", "UnRegistering from location updates ");
            PendingIntent c6 = PendingIntentFactory.c(this.f20121a);
            this.f20122b.removeLocationUpdates(c6);
            c6.cancel();
        }
    }

    @Override // com.webengage.sdk.android.r1
    public List<a> a(Intent intent) {
        C0261k a6;
        List list;
        try {
            if (!n2.d() || (a6 = C0261k.a(intent)) == null || a6.f409a != -1 || (list = a6.f411c) == null || list.size() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new a(((InterfaceC0259i) it.next()).getRequestId(), a6.f412d, a6.f410b));
            }
            return arrayList;
        } catch (Exception e6) {
            Logger.e("WebEngage", "Exception while detecting geofence transition " + e6);
            return null;
        }
    }

    @Override // com.webengage.sdk.android.r1
    public Location b(Intent intent) {
        LocationResult locationResult;
        if (n2.m()) {
            Parcelable.Creator<LocationResult> creator = LocationResult.CREATOR;
            if (intent != null && (intent.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT") || intent.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT_BYTES"))) {
                if (intent != null && (intent.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT") || intent.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT_BYTES"))) {
                    locationResult = (LocationResult) o1.c.a(intent, "com.google.android.gms.location.EXTRA_LOCATION_RESULT_BYTES", LocationResult.CREATOR);
                    if (locationResult == null) {
                        locationResult = (LocationResult) intent.getParcelableExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT");
                    }
                } else {
                    locationResult = null;
                }
                List list = locationResult.f11451a;
                int size = list.size();
                if (size == 0) {
                    return null;
                }
                return (Location) list.get(size - 1);
            }
        }
        return null;
    }

    private void a(LocationRequest locationRequest, Context context) {
        if (locationRequest == null || context == null || !n2.i()) {
            return;
        }
        PendingIntent c6 = PendingIntentFactory.c(context.getApplicationContext());
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            this.f20122b.requestLocationUpdates(locationRequest, c6);
        } else {
            Logger.d("WebEngage", "Location Permission not granted, hence not registering Location Updates");
        }
    }

    @Override // com.webengage.sdk.android.r1
    public void a(List<String> list) {
        if (n2.j()) {
            this.f20124d.removeGeofences(PendingIntentFactory.b(this.f20121a));
        }
    }

    @Override // com.webengage.sdk.android.r1
    public void a(double d6, double d7, float f6, String str, WebEngageConfig webEngageConfig) {
        if (ContextCompat.checkSelfPermission(this.f20121a, "android.permission.ACCESS_FINE_LOCATION") != 0 || (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(this.f20121a, "android.permission.ACCESS_BACKGROUND_LOCATION") != 0)) {
            Logger.d("WebEngage", "ACCESS_FINE_LOCATION and ACCESS_BACKGROUND_LOCATION are required to activate for geofence");
            return;
        }
        if (!n2.e() || !n2.f() || !n2.j()) {
            Logger.e("WebEngage", "Kindly update play-services-location to v21.0.1 or higher to register for register geofence.");
            return;
        }
        boolean z = d6 >= -90.0d && d6 <= 90.0d;
        StringBuilder sb = new StringBuilder(String.valueOf(d6).length() + 18);
        sb.append("Invalid latitude: ");
        sb.append(d6);
        C0968q.a(sb.toString(), z);
        boolean z6 = d7 >= -180.0d && d7 <= 180.0d;
        StringBuilder sb2 = new StringBuilder(String.valueOf(d7).length() + 19);
        sb2.append("Invalid longitude: ");
        sb2.append(d7);
        C0968q.a(sb2.toString(), z6);
        boolean z7 = f6 > 0.0f;
        StringBuilder sb3 = new StringBuilder(String.valueOf(f6).length() + 16);
        sb3.append("Invalid radius: ");
        sb3.append(f6);
        C0968q.a(sb3.toString(), z7);
        C0968q.j(str, "Request ID can't be set to null");
        zzek zzekVar = new zzek(str, 3, (short) 1, d6, d7, f6, -1L, 0, -1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(zzekVar);
        C0968q.a("No geofence has been added to this request.", !arrayList.isEmpty());
        this.f20124d.addGeofences(new C0262l(4, null, new ArrayList(arrayList)), PendingIntentFactory.b(this.f20121a));
        if (webEngageConfig == null || webEngageConfig.getLocationTrackingStrategy() == LocationTrackingStrategy.ACCURACY_BEST) {
            return;
        }
        Logger.w("WebEngage", "Current location tracking strategy is " + webEngageConfig.getLocationTrackingStrategy() + ", for better geofencing results use WebEngage.get().setLocationTrackingStrategy(LocationTrackingStrategy.ACCURACY_BEST)");
    }

    @Override // com.webengage.sdk.android.r1
    public void a(long j6, long j7, float f6, int i) {
        if (!n2.l()) {
            Logger.e("WebEngage", "Kindly update play-services-location to v21.0.1 or higher to register for location updates ");
            return;
        }
        LocationRequest.a aVar = new LocationRequest.a(i, j6);
        aVar.d(j7);
        C0968q.a("minUpdateDistanceMeters must be greater than or equal to 0", f6 >= 0.0f);
        aVar.g = f6;
        LocationRequest a6 = aVar.a();
        this.f20123c = a6;
        a(a6, this.f20121a);
    }
}
