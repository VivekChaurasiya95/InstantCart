package coil3.fetch;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import coil3.o;
import coil3.request.l;
import coil3.t;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.nio.ByteBuffer;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13594a;

    public /* synthetic */ a(int i2) {
        this.f13594a = i2;
    }

    @Override // coil3.fetch.h
    public final i a(Object obj, l lVar, o oVar) {
        int i2 = 0;
        int i3 = 1;
        int i4 = 2;
        switch (this.f13594a) {
            case 0:
                t tVar = (t) obj;
                Bitmap.Config[] configArr = coil3.util.l.f13891a;
                if (Intrinsics.e(tVar.f13871c, "file") && Intrinsics.e(CollectionsKt.firstOrNull(coil3.l.c(tVar)), "android_asset")) {
                    return new b(tVar, lVar, i2);
                }
                return null;
            case 1:
                return new c((Bitmap) obj);
            case 2:
                return new d((byte[]) obj, lVar, i2);
            case 3:
                return new d((ByteBuffer) obj, lVar, i3);
            case 4:
                t tVar2 = (t) obj;
                if (Intrinsics.e(tVar2.f13871c, FirebaseAnalytics.Param.CONTENT)) {
                    return new f(tVar2, lVar);
                }
                return null;
            case 5:
                t tVar3 = (t) obj;
                if (Intrinsics.e(tVar3.f13871c, "data")) {
                    return new b(tVar3, lVar, i3);
                }
                return null;
            case 6:
                return new d((Drawable) obj, lVar, i4);
            case 7:
                t tVar4 = (t) obj;
                String str = tVar4.f13871c;
                if ((str != null && !str.equals("file")) || tVar4.f13873e == null) {
                    return null;
                }
                Bitmap.Config[] configArr2 = coil3.util.l.f13891a;
                if (Intrinsics.e(tVar4.f13871c, "file") && Intrinsics.e(CollectionsKt.firstOrNull(coil3.l.c(tVar4)), "android_asset")) {
                    return null;
                }
                return new b(tVar4, lVar, i4);
            case 8:
                t tVar5 = (t) obj;
                if (Intrinsics.e(tVar5.f13871c, "jar:file")) {
                    return new b(tVar5, lVar, 3);
                }
                return null;
            default:
                t tVar6 = (t) obj;
                if (Intrinsics.e(tVar6.f13871c, "android.resource")) {
                    return new b(tVar6, lVar, 4);
                }
                return null;
        }
    }
}
