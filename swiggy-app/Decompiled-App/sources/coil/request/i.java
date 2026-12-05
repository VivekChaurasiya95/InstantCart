package coil.request;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import coil.memory.MemoryCache$Key;
import coil.size.Precision;
import coil.size.Scale;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlinx.coroutines.z;
import okhttp3.Headers;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13339a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public coil.target.b f13341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j f13342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MemoryCache$Key f13343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f13344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Precision f13345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f13346i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public coil.transition.e f13347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Headers.Builder f13348k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f13349l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f13350m;
    public Boolean n;
    public final boolean o;
    public CachePolicy p;
    public CachePolicy q;
    public o r;
    public MemoryCache$Key s;
    public Integer t;
    public Integer u;
    public coil.size.g v;
    public Scale w;
    public Lifecycle x;
    public coil.size.g y;
    public Scale z;

    public i(k kVar, Context context) {
        this.f13339a = context;
        this.b = kVar.F;
        this.f13340c = kVar.b;
        this.f13341d = kVar.f13352c;
        this.f13342e = kVar.f13353d;
        this.f13343f = kVar.f13354e;
        this.f13344g = kVar.f13355f;
        c cVar = kVar.E;
        this.f13345h = cVar.f13331d;
        this.f13346i = kVar.f13358i;
        this.f13347j = cVar.f13330c;
        this.f13348k = kVar.f13360k.newBuilder();
        this.f13349l = p0.s(kVar.f13361l.f13385a);
        this.f13350m = kVar.f13362m;
        this.n = cVar.f13332e;
        this.o = kVar.p;
        this.p = cVar.f13333f;
        this.q = cVar.f13334g;
        q qVar = kVar.A;
        qVar.getClass();
        this.r = new o(qVar);
        this.s = kVar.B;
        this.t = kVar.C;
        this.u = kVar.D;
        this.v = cVar.f13329a;
        this.w = cVar.b;
        if (kVar.f13351a == context) {
            this.x = kVar.x;
            this.y = kVar.y;
            this.z = kVar.z;
        } else {
            this.x = null;
            this.y = null;
            this.z = null;
        }
    }

    public static void i(i iVar, String str) {
        String string = str == null ? null : str.toString();
        o oVar = iVar.r;
        if (oVar == null) {
            oVar = new o(0);
            iVar.r = oVar;
        }
        oVar.f13376a.put("swiggy_glide_bucket", new p(str, string));
    }

    public final void a() {
        this.n = Boolean.FALSE;
    }

    public final k b() {
        z zVar;
        Object obj;
        coil.size.g eVar;
        Object obj2 = this.f13340c;
        if (obj2 == null) {
            obj2 = m.b;
        }
        Object obj3 = obj2;
        coil.target.b bVar = this.f13341d;
        j jVar = this.f13342e;
        MemoryCache$Key memoryCache$Key = this.f13343f;
        String str = this.f13344g;
        b bVar2 = this.b;
        Bitmap.Config config = bVar2.f13324g;
        Precision precision = this.f13345h;
        if (precision == null) {
            precision = bVar2.f13323f;
        }
        Precision precision2 = precision;
        List list = this.f13346i;
        coil.transition.e eVar2 = this.f13347j;
        if (eVar2 == null) {
            eVar2 = bVar2.f13322e;
        }
        coil.transition.e eVar3 = eVar2;
        Headers.Builder builder = this.f13348k;
        Headers headersBuild = builder == null ? null : builder.build();
        if (headersBuild == null) {
            headersBuild = coil.util.h.f13423c;
        } else {
            Bitmap.Config[] configArr = coil.util.h.f13422a;
        }
        Headers headers = headersBuild;
        LinkedHashMap linkedHashMap = this.f13349l;
        t tVar = linkedHashMap == null ? null : new t(coil.util.c.d(linkedHashMap));
        if (tVar == null) {
            tVar = t.b;
        }
        t tVar2 = tVar;
        Boolean bool = this.n;
        boolean zBooleanValue = bool == null ? this.b.f13325h : bool.booleanValue();
        this.b.getClass();
        CachePolicy cachePolicy = this.p;
        if (cachePolicy == null) {
            cachePolicy = this.b.f13326i;
        }
        CachePolicy cachePolicy2 = cachePolicy;
        CachePolicy cachePolicy3 = this.q;
        if (cachePolicy3 == null) {
            cachePolicy3 = this.b.f13327j;
        }
        CachePolicy cachePolicy4 = cachePolicy3;
        b bVar3 = this.b;
        CachePolicy cachePolicy5 = bVar3.f13328k;
        z zVar2 = bVar3.f13319a;
        z zVar3 = bVar3.b;
        z zVar4 = bVar3.f13320c;
        z zVar5 = bVar3.f13321d;
        Lifecycle lifecycle = this.x;
        Context context = this.f13339a;
        if (lifecycle == null) {
            coil.target.b bVar4 = this.f13341d;
            zVar = zVar5;
            Object context2 = bVar4 instanceof coil.target.a ? ((coil.target.a) bVar4).b.getContext() : context;
            while (true) {
                if (context2 instanceof LifecycleOwner) {
                    lifecycle = ((LifecycleOwner) context2).getLifecycle();
                    break;
                }
                if (!(context2 instanceof ContextWrapper)) {
                    lifecycle = null;
                    break;
                }
                context2 = ((ContextWrapper) context2).getBaseContext();
            }
            if (lifecycle == null) {
                lifecycle = h.f13338a;
            }
        } else {
            zVar = zVar5;
        }
        Lifecycle lifecycle2 = lifecycle;
        coil.size.g cVar = this.v;
        if (cVar == null && (cVar = this.y) == null) {
            coil.target.b bVar5 = this.f13341d;
            if (bVar5 instanceof coil.target.a) {
                ImageView imageView = ((coil.target.a) bVar5).b;
                if (imageView != null) {
                    ImageView.ScaleType scaleType = imageView.getScaleType();
                    obj = obj3;
                    if (scaleType == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX) {
                        eVar = new coil.size.d(coil.size.f.f13399c);
                    }
                    cVar = eVar;
                } else {
                    obj = obj3;
                }
                eVar = new coil.size.e(imageView);
                cVar = eVar;
            } else {
                obj = obj3;
                cVar = new coil.size.c(context);
            }
        } else {
            obj = obj3;
        }
        coil.size.g gVar = cVar;
        Scale scale = this.w;
        if (scale == null && (scale = this.z) == null) {
            coil.size.g gVar2 = this.v;
            coil.size.e eVar4 = gVar2 instanceof coil.size.e ? (coil.size.e) gVar2 : null;
            View view = eVar4 == null ? null : eVar4.b;
            if (view == null) {
                coil.target.b bVar6 = this.f13341d;
                coil.target.a aVar = bVar6 instanceof coil.target.a ? (coil.target.a) bVar6 : null;
                view = aVar == null ? null : aVar.b;
            }
            if (view instanceof ImageView) {
                Bitmap.Config[] configArr2 = coil.util.h.f13422a;
                ImageView.ScaleType scaleType2 = ((ImageView) view).getScaleType();
                int i2 = scaleType2 == null ? -1 : coil.util.g.f13421a[scaleType2.ordinal()];
                scale = (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) ? Scale.FIT : Scale.FILL;
            } else {
                scale = Scale.FIT;
            }
        }
        Scale scale2 = scale;
        o oVar = this.r;
        q qVar = oVar == null ? null : new q(coil.util.c.d(oVar.f13376a));
        if (qVar == null) {
            qVar = q.b;
        }
        return new k(context, obj, bVar, jVar, memoryCache$Key, str, config, precision2, list, eVar3, headers, tVar2, this.f13350m, zBooleanValue, false, this.o, cachePolicy2, cachePolicy4, cachePolicy5, zVar2, zVar3, zVar4, zVar, lifecycle2, gVar, scale2, qVar, this.s, this.t, this.u, new c(this.v, this.w, this.f13347j, this.f13345h, this.n, this.p, this.q), this.b);
    }

    public final void c(int i2) {
        this.f13347j = i2 > 0 ? new coil.transition.a(i2) : coil.transition.e.f13412a;
    }

    public final void d(boolean z) {
        c(z ? 100 : 0);
    }

    public final void e(String str) {
        this.f13340c = str;
    }

    public final void f(String str) {
        this.f13343f = str == null ? null : new MemoryCache$Key(str);
    }

    public final void g(int i2) {
        this.t = Integer.valueOf(i2);
    }

    public final void h() {
        this.x = null;
        this.y = null;
        this.z = null;
    }

    public final void j(int i2, int i3) {
        this.v = new coil.size.d(new coil.size.f(new coil.size.a(i2), new coil.size.a(i3)));
        h();
    }

    public i(Context context) {
        this.f13339a = context;
        this.b = coil.util.e.f13419a;
        this.f13340c = null;
        this.f13341d = null;
        this.f13342e = null;
        this.f13343f = null;
        this.f13344g = null;
        this.f13345h = null;
        this.f13346i = EmptyList.f87280a;
        this.f13347j = null;
        this.f13348k = null;
        this.f13349l = null;
        this.f13350m = true;
        this.n = null;
        this.o = true;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = null;
        this.z = null;
    }
}
