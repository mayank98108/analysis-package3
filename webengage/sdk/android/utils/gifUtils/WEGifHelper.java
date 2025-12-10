package com.webengage.sdk.android.utils.gifUtils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import androidx.annotation.RequiresApi;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.R;
import com.webengage.sdk.android.actions.exception.ImageLoadException;
import com.webengage.sdk.android.actions.render.g;
import com.webengage.sdk.android.utils.WebEngageUtils;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes4.dex */
public class WEGifHelper {

    /* renamed from: a, reason: collision with root package name */
    a f20212a = null;

    public a a() {
        return this.f20212a;
    }

    @RequiresApi(api = 31)
    public Drawable loadGifFromByteArray(InputStream inputStream) {
        ImageDecoder.Source createSource;
        Drawable decodeDrawable;
        try {
            createSource = ImageDecoder.createSource(a(inputStream, Integer.MAX_VALUE));
            decodeDrawable = ImageDecoder.decodeDrawable(createSource);
            return decodeDrawable;
        } catch (Exception e6) {
            Logger.e("WebEngage", e6.getMessage());
            return null;
        }
    }

    @RequiresApi(api = 28)
    public Drawable loadGifFromFile(Context context, String str) {
        ImageDecoder.Source createSource;
        Drawable decodeDrawable;
        try {
            File file = new File(WebEngageUtils.f(context).getAbsolutePath() + "/" + str);
            if (!file.exists()) {
                return null;
            }
            createSource = ImageDecoder.createSource(file);
            decodeDrawable = ImageDecoder.decodeDrawable(createSource);
            return decodeDrawable;
        } catch (Exception e6) {
            Logger.e("WebEngage", e6.getMessage());
            return null;
        }
    }

    public ArrayList<Bitmap> a(InputStream inputStream) {
        byte[] a6 = a(inputStream, Integer.MAX_VALUE);
        ArrayList<Bitmap> arrayList = new ArrayList<>();
        if (a6.length != 0) {
            this.f20212a = a.a(a6);
            int i = 0;
            while (true) {
                a aVar = this.f20212a;
                if (i >= aVar.f20226N) {
                    break;
                }
                arrayList.add(aVar.b(i));
                i++;
            }
        }
        return arrayList;
    }

    public void a(RemoteViews remoteViews, List<Bitmap> list, Context context, int i) {
        a a6 = a();
        g gVar = new g();
        int i3 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            Bitmap bitmap = list.get(i6);
            RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.gif_item);
            i3 += a6.a(i6);
            gVar.a(bitmap, remoteViews2, R.id.gif_image);
            remoteViews.addView(i, remoteViews2);
        }
        remoteViews.setInt(i, "setFlipInterval", i3 / list.size());
    }

    public byte[] a(InputStream inputStream, int i) {
        int read;
        try {
            if (i < 0) {
                throw new ImageLoadException("len < 0");
            }
            ArrayList<byte[]> arrayList = null;
            int i3 = 0;
            byte[] bArr = null;
            do {
                int min = Math.min(i, 8192);
                byte[] bArr2 = new byte[min];
                int i6 = 0;
                while (true) {
                    read = inputStream.read(bArr2, i6, Math.min(min - i6, i));
                    if (read <= 0) {
                        break;
                    }
                    i6 += read;
                    i -= read;
                }
                if (i6 > 0) {
                    if (2147483639 - i3 < i6) {
                        throw new ImageLoadException("Out of memory");
                    }
                    if (i6 < min) {
                        bArr2 = Arrays.copyOfRange(bArr2, 0, i6);
                    }
                    i3 += i6;
                    if (bArr == null) {
                        bArr = bArr2;
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            arrayList.add(bArr);
                        }
                        arrayList.add(bArr2);
                    }
                }
                if (read < 0) {
                    break;
                }
            } while (i > 0);
            if (arrayList == null) {
                if (bArr != null) {
                    return bArr.length == i3 ? bArr : Arrays.copyOf(bArr, i3);
                }
                throw new ImageLoadException("No byte to read");
            }
            byte[] bArr3 = new byte[i3];
            int i7 = 0;
            for (byte[] bArr4 : arrayList) {
                int min2 = Math.min(bArr4.length, i3);
                System.arraycopy(bArr4, 0, bArr3, i7, min2);
                i7 += min2;
                i3 -= min2;
            }
            return bArr3;
        } catch (Exception unused) {
            return new byte[0];
        }
    }
}
