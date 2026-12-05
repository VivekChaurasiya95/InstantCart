package androidx.activity.result.contract;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f197a;

    public d(int i2) {
        this.f197a = i2;
        if (i2 > 1) {
            return;
        }
        com.google.gson.internal.c.t("Max items must be higher than 1");
        throw null;
    }

    @Override // androidx.activity.result.contract.a
    public final Intent a(Context context, Object obj) {
        androidx.activity.result.j jVar = (androidx.activity.result.j) obj;
        jVar.getClass();
        boolean zF = e.f();
        int i2 = this.f197a;
        if (zF) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(e.e(jVar.f217a));
            int iMin = Math.min(i2, jVar.b);
            if (iMin <= 1 || iMin > MediaStore.getPickImagesMaxLimit()) {
                com.google.gson.internal.c.t("Max items must be greater than 1 and lesser than or equal to MediaStore.getPickImagesMaxLimit()");
                return null;
            }
            intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", iMin);
            jVar.f218c.getClass();
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
            intent.putExtra("android.provider.extra.PICK_IMAGES_IN_ORDER", false);
            return intent;
        }
        if (e.d(context) == null) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(e.e(jVar.f217a));
            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            if (intent2.getType() == null) {
                intent2.setType("*/*");
                intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent2;
        }
        ResolveInfo resolveInfoD = e.d(context);
        if (resolveInfoD == null) {
            defpackage.e.f("Required value was null.");
            return null;
        }
        ActivityInfo activityInfo = resolveInfoD.activityInfo;
        Intent intent3 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
        intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
        intent3.setType(e.e(jVar.f217a));
        int iMin2 = Math.min(i2, jVar.b);
        if (iMin2 <= 1) {
            com.google.gson.internal.c.t("Max items must be greater than 1");
            return null;
        }
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", iMin2);
        jVar.f218c.getClass();
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_IN_ORDER", false);
        return intent3;
    }

    @Override // androidx.activity.result.contract.a
    public final com.airbnb.lottie.network.d b(Context context, Object obj) {
        ((androidx.activity.result.j) obj).getClass();
        return null;
    }

    @Override // androidx.activity.result.contract.a
    public final Object c(Intent intent, int i2) {
        Object arrayList;
        if (i2 != -1) {
            intent = null;
        }
        if (intent != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Uri data = intent.getData();
            if (data != null) {
                linkedHashSet.add(data);
            }
            ClipData clipData = intent.getClipData();
            if (clipData == null && linkedHashSet.isEmpty()) {
                arrayList = EmptyList.f87280a;
            } else {
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i3 = 0; i3 < itemCount; i3++) {
                        Uri uri = clipData.getItemAt(i3).getUri();
                        if (uri != null) {
                            linkedHashSet.add(uri);
                        }
                    }
                }
                arrayList = new ArrayList(linkedHashSet);
            }
            if (arrayList != null) {
                return arrayList;
            }
        }
        return EmptyList.f87280a;
    }
}
