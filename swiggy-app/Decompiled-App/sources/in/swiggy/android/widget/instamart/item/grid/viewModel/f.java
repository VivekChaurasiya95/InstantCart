package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.content.SharedPreferences;
import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.VideoState;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74194a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f74194a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74194a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                SharedPreferences sharedPreferences = ((in.swiggy.android.widget.instamart.item.dependencies.a) obj).f74131i;
                sharedPreferences.getClass();
                if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                    in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                }
                return in.swiggy.android.instamart.utils.b.f54186a;
            case 1:
                q qVar = (q) obj;
                com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                CornerRadius cornerRadius = qVar.f74273f;
                if (cornerRadius != null) {
                    mVar.d(qVar.F0(Float.valueOf(cornerRadius.getBottomLeft())));
                    mVar.f(qVar.F0(Float.valueOf(cornerRadius.getBottomRight())));
                    mVar.h(qVar.F0(Float.valueOf(cornerRadius.getTopLeft())));
                    mVar.j(qVar.F0(Float.valueOf(cornerRadius.getTopRight())), 0);
                }
                return mVar.a();
            case 2:
                g0 g0Var = (g0) obj;
                g0Var.y1(g0Var.Z);
                return Unit.f87273a;
            case 3:
                h0 h0Var = (h0) obj;
                return in.swiggy.android.commons.utils.contextservice.c.l(h0Var.f74212a.b, 0, h0Var.f74214d, h0Var.f74213c, h0Var.b, 48);
            case 4:
                in.swiggy.android.discovery.services.k kVar = ((l0) obj).u2.f42856l;
                if (kVar != null) {
                    kVar.invoke();
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.discovery.services.k kVar2 = ((m0) obj).n2.f42856l;
                if (kVar2 != null) {
                    kVar2.invoke();
                }
                return Unit.f87273a;
            case 6:
                return Integer.valueOf(m1.R2((m1) obj));
            case 7:
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                return in.swiggy.android.instamart_tooltip_kit.u.l(((w1) obj).T0().f74131i);
            case 8:
                in.swiggy.android.commonsui.model.e eVarQ = in.swiggy.android.dovoucher.di.a.q((View) obj);
                return new LabelViewAttributes(eVarQ.f32302a, eVarQ.b, eVarQ.f32303c, eVarQ.f32304d);
            default:
                m2 m2Var = (m2) obj;
                boolean z = m2Var.L;
                in.swiggy.android.tejas.im.topPicks.data.a aVar = m2Var.K;
                if (!z) {
                    return null;
                }
                String strA = aVar != null ? aVar.a() : null;
                String strC = aVar != null ? aVar.c() : null;
                VideoState videoState = new VideoState(0, 0L);
                videoState.isVideoMuted = true;
                return new ExoPlayerCustomVideoModel(strA, strC, false, true, true, true, 0L, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, videoState, false, false, false, false, 0, m2Var.I, 21700, null);
        }
    }
}
