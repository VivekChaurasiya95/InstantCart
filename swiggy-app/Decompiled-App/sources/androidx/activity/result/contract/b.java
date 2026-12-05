package androidx.activity.result.contract;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f196a;

    public /* synthetic */ b(int i2) {
        this.f196a = i2;
    }

    @Override // androidx.activity.result.contract.a
    public final Intent a(Context context, Object obj) {
        switch (this.f196a) {
            case 0:
                String[] strArr = (String[]) obj;
                strArr.getClass();
                Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).setType("*/*");
                type.getClass();
                return type;
            case 1:
                return d(context, (androidx.activity.result.j) obj);
            default:
                Uri uri = (Uri) obj;
                uri.getClass();
                Intent intentPutExtra = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uri);
                intentPutExtra.getClass();
                return intentPutExtra;
        }
    }

    @Override // androidx.activity.result.contract.a
    public final com.airbnb.lottie.network.d b(Context context, Object obj) {
        switch (this.f196a) {
            case 0:
                ((String[]) obj).getClass();
                break;
            case 1:
                ((androidx.activity.result.j) obj).getClass();
                break;
            default:
                ((Uri) obj).getClass();
                break;
        }
        return null;
    }

    @Override // androidx.activity.result.contract.a
    public final Object c(Intent intent, int i2) {
        List arrayList;
        switch (this.f196a) {
            case 0:
                if (i2 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                if (i2 != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data = intent.getData();
                if (data != null) {
                    return data;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data2 = intent.getData();
                if (data2 != null) {
                    linkedHashSet.add(data2);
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
                return (Uri) CollectionsKt.firstOrNull(arrayList);
            default:
                return Boolean.valueOf(i2 == -1);
        }
    }

    public Intent d(Context context, androidx.activity.result.j jVar) {
        context.getClass();
        jVar.getClass();
        if (e.f()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(e.e(jVar.f217a));
            jVar.f218c.getClass();
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", 1);
            return intent;
        }
        if (e.d(context) == null) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(e.e(jVar.f217a));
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
        jVar.f218c.getClass();
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", 1);
        return intent3;
    }

    public /* synthetic */ b(boolean z, int i2) {
        this.f196a = i2;
    }
}
