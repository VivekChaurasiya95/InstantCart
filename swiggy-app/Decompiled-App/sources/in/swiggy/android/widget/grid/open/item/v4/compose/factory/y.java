package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.Surface;
import androidx.compose.runtime.h1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.dls.im.componentkit.items.q0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements in.swiggy.android.commonsui.exoplayerpool.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72567a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.exoplayerpool.c f72568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f72569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f72570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f72571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q0 f72572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f72573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f72574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f72575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h1 f72576k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h1 f72577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j0 f72578m;

    public y(String str, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.exoplayerpool.c cVar, Function0 function0, u uVar, u uVar2, in.swiggy.android.widget.grid.dish.first.compose.e0 e0Var) {
        str.getClass();
        sharedPreferences.getClass();
        cVar.getClass();
        this.f72567a = str;
        this.b = sharedPreferences;
        this.f72568c = cVar;
        this.f72569d = function0;
        this.f72570e = uVar;
        this.f72571f = uVar2;
        this.f72576k = androidx.compose.runtime.t.p(Boolean.TRUE);
        final int i2 = 0;
        this.f72577l = androidx.compose.runtime.t.p(new in.swiggy.android.widget.grid.open.item.v4.compose.kit.c0(1.0f, 0, 0, 0));
        final int i3 = 1;
        this.f72578m = new j0(new in.swiggy.dls.im.componentkit.items.e0(str, new kotlin.jvm.functions.c(this) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.factory.v
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i4 = i2;
                y yVar = this.b;
                switch (i4) {
                    case 0:
                        Context context = (Context) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        int iIntValue2 = ((Integer) obj3).intValue();
                        context.getClass();
                        return VideoPlayerUtil.INSTANCE.providesMediaSource(context, yVar.b, String.valueOf(in.swiggy.android.widget.instamart.item.kit.transformer.a.f74445a.b(Uri.parse(in.swiggy.android.commons.utils.imageutil.g.s(yVar.f72567a, context, iIntValue2, iIntValue, false, BusinessLine.Instamart, false, 80)))), yVar.f72567a);
                    default:
                        Context context2 = (Context) obj;
                        String str2 = (String) obj2;
                        String str3 = (String) obj3;
                        context2.getClass();
                        str2.getClass();
                        str3.getClass();
                        return VideoPlayerUtil.INSTANCE.providesMediaSource(context2, yVar.b, str2, str3);
                }
            }
        }, new kotlin.jvm.functions.c(this) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.factory.v
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i4 = i3;
                y yVar = this.b;
                switch (i4) {
                    case 0:
                        Context context = (Context) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        int iIntValue2 = ((Integer) obj3).intValue();
                        context.getClass();
                        return VideoPlayerUtil.INSTANCE.providesMediaSource(context, yVar.b, String.valueOf(in.swiggy.android.widget.instamart.item.kit.transformer.a.f74445a.b(Uri.parse(in.swiggy.android.commons.utils.imageutil.g.s(yVar.f72567a, context, iIntValue2, iIntValue, false, BusinessLine.Instamart, false, 80)))), yVar.f72567a);
                    default:
                        Context context2 = (Context) obj;
                        String str2 = (String) obj2;
                        String str3 = (String) obj3;
                        context2.getClass();
                        str2.getClass();
                        str3.getClass();
                        return VideoPlayerUtil.INSTANCE.providesMediaSource(context2, yVar.b, str2, str3);
                }
            }
        }, "", new x(this), new x(this), e0Var, new w(this, 0), false), new w(this, 1), new w(this, 2));
    }

    public final void b(Surface surface) {
        surface.getClass();
        if (this.f72575j) {
            return;
        }
        j0 j0Var = this.f72578m;
        j0Var.getClass();
        if (j0Var.s || j0Var.f72539e != surface) {
            return;
        }
        j0Var.f72539e = null;
        j0Var.c();
        j0Var.f72546l = false;
        j0Var.f72547m = false;
    }

    public final void d() {
        if (this.f72575j) {
            return;
        }
        this.f72575j = true;
        this.f72573h = false;
        this.f72574i = false;
        j0 j0Var = this.f72578m;
        if (j0Var.s) {
            return;
        }
        j0Var.s = true;
        j0Var.f72539e = null;
        j0Var.c();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void onPlayerAvailable(com.google.android.exoplayer2.r rVar) {
        q0 q0Var = this.f72572g;
        if (q0Var != null) {
            q0Var.onPlayerAvailable(rVar);
        }
        if (this.f72572g == null) {
            releasePlayer();
        }
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void releasePlayer() {
        q0 q0Var = this.f72572g;
        if (q0Var != null) {
            q0Var.releasePlayer();
        }
        in.swiggy.android.commonsui.exoplayerpool.c cVar = this.f72568c;
        cVar.c(this);
        cVar.e(this);
    }
}
