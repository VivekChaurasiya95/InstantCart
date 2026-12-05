package in.swiggy.android.feature.rating.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.p;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements in.swiggy.android.mvvm.base.a, in.swiggy.android.commonsui.cornerradius.a, in.swiggy.android.commonsui.padding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commonsui.cornerradius.b f50033a;
    public final /* synthetic */ in.swiggy.android.commonsui.padding.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f50034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f50035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f50036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f50037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function2 f50038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f50039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f50040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f50041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f50042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f50043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableDouble f50044m;
    public final ObservableField n;
    public final ObservableFloat o;
    public final ObservableBoolean p;
    public final ObservableBoolean q;
    public final ObservableField r;
    public final String s;
    public final ObservableField t;
    public final Lazy u;
    public final ObservableBoolean v;
    public final ObservableBoolean w;
    public final h x;
    public final ObservableField y;
    public androidx.databinding.b z;

    /* JADX WARN: Type inference failed for: r1v14, types: [in.swiggy.android.feature.rating.viewmodel.h] */
    public i(g gVar, in.swiggy.android.commonsui.utils.dls.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar2, boolean z, in.swiggy.android.listingkit.interfaces.k kVar2, Function2 function2, Function1 function1, in.swiggy.android.commonsui.utils.dls.i iVar, String str, String str2) {
        gVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        kVar2.getClass();
        this.f50033a = new in.swiggy.android.commonsui.cornerradius.b();
        this.b = new in.swiggy.android.commonsui.padding.b();
        this.f50034c = gVar;
        this.f50035d = aVar;
        this.f50036e = aVar2;
        this.f50037f = kVar2;
        this.f50038g = function2;
        this.f50039h = function1;
        this.f50040i = iVar;
        this.f50041j = str;
        this.f50042k = str2;
        this.f50043l = new ObservableField(gVar.b);
        this.f50044m = new ObservableDouble(gVar.f50026c.doubleValue());
        g gVar2 = this.f50034c;
        this.n = new ObservableField(gVar2.f50027d);
        Float f2 = gVar2.f50028e;
        this.o = new ObservableFloat(f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        final int i2 = 0;
        this.p = new ObservableBoolean(false);
        final int i3 = 1;
        this.q = new ObservableBoolean(!z);
        this.r = new ObservableField();
        this.s = this.f50034c.f50029f;
        this.t = new ObservableField();
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.rating.viewmodel.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                i iVar2 = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = iVar2.f50040i;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 30);
                        }
                        return null;
                    default:
                        iVar2.v.f(true);
                        iVar2.w.f(true);
                        return Unit.f87273a;
                }
            }
        });
        this.v = new ObservableBoolean();
        this.w = new ObservableBoolean(false);
        this.x = new Function0(this) { // from class: in.swiggy.android.feature.rating.viewmodel.h
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                i iVar2 = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar3 = iVar2.f50040i;
                        if (iVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar3, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 30);
                        }
                        return null;
                    default:
                        iVar2.v.f(true);
                        iVar2.w.f(true);
                        return Unit.f87273a;
                }
            }
        };
        this.y = new ObservableField("");
    }

    @Override // in.swiggy.android.commonsui.padding.a
    public final void a(float f2) {
        this.b.a(f2);
    }

    @Override // in.swiggy.android.commonsui.cornerradius.a
    public final void b(float f2, float f3) {
        this.f50033a.b(f2, f3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() throws JSONException {
        double d2 = this.f50044m.b / 100.0d;
        StringBuilder sb = new StringBuilder();
        if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            sb.append("₹" + ((int) d2));
        }
        String str = (String) this.n.b;
        if (p.f(str) != null) {
            if (sb.length() > 0) {
                sb.append(" • ");
            }
            sb.append(str);
        }
        this.r.f(sb.toString());
        Float f2 = this.f50034c.f50028e;
        float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
        ObservableFloat observableFloat = this.o;
        observableFloat.f(fFloatValue);
        Float f3 = this.f50034c.f50028e;
        boolean z = false;
        if (f3 != null && f3.floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            z = true;
        }
        this.p.f(z);
        String str2 = this.f50034c.f50030g;
        if (str2 != null && (!StringsKt.T(str2))) {
            this.y.f(this.f50034c.f50030g);
            this.t.f("Share additional details");
        }
        androidx.databinding.b bVar = this.z;
        if (bVar != null) {
            observableFloat.y3(bVar);
        }
        this.z = null;
        androidx.databinding.b bVar2 = new androidx.databinding.b(this, 19);
        observableFloat.z(bVar2);
        this.z = bVar2;
        String str3 = this.f50034c.f50031h;
        if (str3 == null) {
            str3 = "";
        }
        in.swiggy.android.overlays.imRatingCrouton.util.a.g(this.f50036e, this.f50041j, str3, this.f50042k);
    }
}
