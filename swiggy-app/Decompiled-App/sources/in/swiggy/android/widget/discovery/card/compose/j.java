package in.swiggy.android.widget.discovery.card.compose;

import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.u2;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.m1;
import com.google.android.exoplayer2.r;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f70389a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f70390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f70391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f70392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.discovery.card.compose.kit.k f70393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f70394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d0 f70395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f70396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h1 f70397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h1 f70398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h1 f70399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g1 f70400m;
    public final /* synthetic */ g1 n;
    public final /* synthetic */ u2 o;
    public final /* synthetic */ h1 p;
    public final /* synthetic */ g1 q;
    public final /* synthetic */ h1 r;
    public final /* synthetic */ h1 s;
    public final /* synthetic */ h1 t;
    public final /* synthetic */ g1 u;
    public final /* synthetic */ g1 v;

    public j(r rVar, h1 h1Var, h1 h1Var2, h1 h1Var3, h1 h1Var4, in.swiggy.android.widget.discovery.card.compose.kit.k kVar, Map map, d0 d0Var, h1 h1Var5, h1 h1Var6, h1 h1Var7, h1 h1Var8, g1 g1Var, g1 g1Var2, u2 u2Var, h1 h1Var9, g1 g1Var3, h1 h1Var10, h1 h1Var11, h1 h1Var12, g1 g1Var4, g1 g1Var5) {
        this.f70389a = rVar;
        this.b = h1Var;
        this.f70390c = h1Var2;
        this.f70391d = h1Var3;
        this.f70392e = h1Var4;
        this.f70393f = kVar;
        this.f70394g = map;
        this.f70395h = d0Var;
        this.f70396i = h1Var5;
        this.f70397j = h1Var6;
        this.f70398k = h1Var7;
        this.f70399l = h1Var8;
        this.f70400m = g1Var;
        this.n = g1Var2;
        this.o = u2Var;
        this.p = h1Var9;
        this.q = g1Var3;
        this.r = h1Var10;
        this.s = h1Var11;
        this.t = h1Var12;
        this.u = g1Var4;
        this.v = g1Var5;
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlaybackStateChanged(int i2) {
        in.swiggy.android.widget.discovery.card.compose.kit.l lVar;
        if (i2 == 4 && (lVar = (in.swiggy.android.widget.discovery.card.compose.kit.l) this.f70396i.getValue()) != null) {
            this.f70389a.stop();
            h1 h1Var = this.f70397j;
            int iIntValue = ((Number) h1Var.getValue()).intValue();
            int size = lVar.f70436c.size() - 1;
            h1 h1Var2 = this.p;
            h1 h1Var3 = this.f70390c;
            u2 u2Var = this.o;
            g1 g1Var = this.f70400m;
            h1 h1Var4 = this.f70399l;
            h1 h1Var5 = this.f70398k;
            g1 g1Var2 = this.n;
            if (iIntValue < size) {
                int iIntValue2 = ((Number) h1Var.getValue()).intValue() + 1;
                h1Var5.setValue(RegionUtil.REGION_STRING_AUTO);
                h1Var4.setValue("RIGHT");
                ((s2) g1Var).j(iIntValue2);
                s2 s2Var = (s2) g1Var2;
                s2Var.j(s2Var.i() + 1);
                u2Var.j(System.currentTimeMillis());
                ((Function1) h1Var3.getValue()).invoke(new in.swiggy.android.widget.discovery.card.compose.kit.a(((Number) h1Var2.getValue()).intValue(), iIntValue2, RegionUtil.REGION_STRING_AUTO, "RIGHT"));
                return;
            }
            in.swiggy.android.widget.discovery.card.compose.kit.k kVar = this.f70393f;
            if (kVar.f70425d.isEmpty()) {
                return;
            }
            int iIntValue3 = (((Number) h1Var2.getValue()).intValue() + 1) % kVar.f70425d.size();
            h1Var5.setValue(RegionUtil.REGION_STRING_AUTO);
            h1Var4.setValue("RIGHT");
            ((s2) g1Var).j(0);
            s2 s2Var2 = (s2) g1Var2;
            s2Var2.j(s2Var2.i() + 1);
            Integer num = (Integer) this.f70394g.get(Integer.valueOf(iIntValue3));
            if (num != null) {
                d0.j(this.f70395h, num.intValue());
            }
            ((s2) this.q).j(iIntValue3);
            this.r.setValue(Boolean.TRUE);
            u2Var.j(System.currentTimeMillis());
            ((Function1) h1Var3.getValue()).invoke(new in.swiggy.android.widget.discovery.card.compose.kit.a(iIntValue3, 0, RegionUtil.REGION_STRING_AUTO, "RIGHT"));
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onPlayerError(PlaybackException playbackException) {
        playbackException.getClass();
        this.b.setValue(Boolean.FALSE);
        Function1 function1 = (Function1) this.f70390c.getValue();
        int i2 = playbackException.f16843a;
        String strA = playbackException.a();
        String message = playbackException.getMessage();
        if (message == null) {
            message = "";
        }
        h1 h1Var = this.s;
        function1.invoke(new in.swiggy.android.widget.discovery.card.compose.kit.f(i2, strA, message, (String) h1Var.getValue()));
        if (!((Boolean) this.t.getValue()).booleanValue() || StringsKt.T((String) h1Var.getValue())) {
            return;
        }
        s2 s2Var = (s2) this.u;
        if (s2Var.i() < 1) {
            s2Var.j(s2Var.i() + 1);
            s2 s2Var2 = (s2) this.v;
            s2Var2.j(s2Var2.i() + 1);
        }
    }

    @Override // com.google.android.exoplayer2.m1
    public final void onRenderedFirstFrame() {
        this.b.setValue(Boolean.TRUE);
        Function1 function1 = (Function1) this.f70390c.getValue();
        int iIntValue = ((Number) this.f70391d.getValue()).intValue();
        int iIntValue2 = ((Number) this.f70392e.getValue()).intValue();
        long duration = this.f70389a.getDuration();
        if (duration < 0) {
            duration = 0;
        }
        function1.invoke(new in.swiggy.android.widget.discovery.card.compose.kit.g(iIntValue, iIntValue2, duration));
    }
}
