package in.swiggy.android.commonsui.alternatecachekeys.transformers;

import android.content.Context;
import com.bumptech.glide.manager.q;
import com.facebook.network.connectionclass.ConnectionQuality;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f32095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f32096f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Context context, String str, boolean z, int i2) {
        super(context, str, z);
        this.f32095e = i2;
        this.f32096f = context;
    }

    @Override // in.swiggy.android.commonsui.alternatecachekeys.transformers.f
    public final int c(int i2, q qVar) {
        int i3 = this.f32095e;
        Context context = this.f32096f;
        qVar.getClass();
        switch (i3) {
            case 0:
                ConnectionQuality connectionQualityC = qVar.c(context);
                return (connectionQualityC != null ? c.f32094a[connectionQualityC.ordinal()] : -1) == 1 ? (int) (i2 / 1.66f) : i2;
            default:
                ConnectionQuality connectionQualityC2 = qVar.c(context);
                int i4 = connectionQualityC2 != null ? e.f32097a[connectionQualityC2.ordinal()] : -1;
                return (i4 == 1 || i4 == 2) ? i2 : (int) (i2 / 1.33f);
        }
    }
}
