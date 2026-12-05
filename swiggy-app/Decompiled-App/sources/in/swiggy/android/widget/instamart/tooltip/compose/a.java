package in.swiggy.android.widget.instamart.tooltip.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.layout.p;
import androidx.compose.ui.q;
import com.facebook.appevents.iap.t;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.feature.egregiouscart.d;
import in.swiggy.android.feature.fingerprint.e;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.menu.combo.item.compose.g;
import in.swiggy.android.widget.menu.combo.item.compose.kit.k;
import in.swiggy.android.widget.menu.cross.sell.compose.i;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.l;
import in.swiggy.android.widget.menu.header.compose.h0;
import in.swiggy.android.widget.menu.header.compose.kit.m1;
import in.swiggy.android.widget.presearchquery.compose.b0;
import in.swiggy.android.widget.restaurant.card.compose.u0;
import in.swiggy.android.widget.restaurant.card.compose.v0;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.RestaurantCollectionHeaderTitleTypography;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.c;
import in.swiggy.android.widget.restaurant.collection.header.compose.kit.f;
import in.swiggy.android.widget.rig.compose.c0;
import in.swiggy.android.widget.rig.compose.kit.c1;
import in.swiggy.android.widget.rig.compose.kit.r1;
import in.swiggy.android.widget.rig.compose.kit.w;
import in.swiggy.android.widget.rig.compose.t0;
import in.swiggy.android.widget.rig.compose.y0;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74451a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f74452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f74453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f74454e;

    public /* synthetic */ a(f fVar, c cVar, Function0 function0, int i2) {
        this.f74451a = 21;
        this.f74453d = fVar;
        this.f74454e = cVar;
        this.b = function0;
        this.f74452c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f74451a;
        int i3 = this.f74452c;
        Object obj3 = this.b;
        Object obj4 = this.f74454e;
        Object obj5 = this.f74453d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                b.e((String) obj5, (p) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                t.d((in.swiggy.android.widget.label.compose.f) obj5, (Function0) obj4, (q) obj3, (m) obj, j.t(1), this.f74452c);
                break;
            case 2:
                ((Integer) obj2).getClass();
                d.b((in.swiggy.android.widget.menu.category.footer.compose.kit.c) obj5, (q) obj3, (Function0) obj4, (m) obj, j.t(i3 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                e.m((k) obj5, (g) obj4, (Function0) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                e.o((k) obj5, (Function0) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                i.f((in.swiggy.android.widget.menu.cross.sell.compose.kit.m) obj5, (Function1) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.home.bookinghud.f.d((in.swiggy.android.widget.menu.error.state.compose.b) obj5, (Function0) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.p.d((l) obj5, (in.swiggy.android.dls.imageloading.a) obj4, (Function1) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.p.b((l) obj5, (Function1) obj4, (Function1) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                h0.v((m1) obj5, (y) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.horizontal.carousel.compose.g.a((in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c) obj5, (q) obj3, (Function1) obj4, (m) obj, j.t(i3 | 1));
                break;
            case 11:
                ((Integer) obj2).intValue();
                in.swiggy.android.orderdetails.utils.b.e((in.swiggy.android.widget.menu.vertical.item.compose.kit.e) obj5, (Function0) obj4, (Function0) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.b.e((in.swiggy.android.widget.page.header.compose.a) obj5, (y) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 13:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.clustercard.di.a.i((in.swiggy.android.widget.paybill.generation.compose.p) obj5, (y) obj4, (ThemeColorMode) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                int iT = j.t(1);
                b0.j((List) obj5, this.f74452c, (Function2) obj4, (q) obj3, (m) obj, iT);
                break;
            case 15:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.quick.item.compose.e.i((in.swiggy.android.widget.quick.item.compose.kit.l) obj5, (Function0) obj4, (Function0) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rating.item.compose.b.c((in.swiggy.android.widget.rating.item.compose.kit.d) obj5, (Function1) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                h.f((in.swiggy.android.widget.removefilter.v3.compose.kit.b) obj5, (q) obj3, (Function0) obj4, (m) obj, j.t(i3 | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                ((u0) obj5).i((v0) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                ((u0) obj5).e((v0) obj4, (y) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.restaurant.collection.header.compose.c.d((f) obj5, (Function0) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.restaurant.collection.header.compose.c.e((f) obj5, (c) obj4, (Function0) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.restaurant.collection.header.compose.c.f((f) obj5, (in.swiggy.android.widget.restaurant.collection.header.compose.kit.d) obj4, (Function0) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 23:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.restaurant.collection.header.compose.c.c((String) obj5, (RestaurantCollectionHeaderTitleTypography) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 24:
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.rig.compose.q.a((in.swiggy.android.widget.rig.compose.kit.m) obj5, (k0) obj4, (Function0) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                c0.h((in.swiggy.android.widget.rig.compose.kit.t) obj5, (TextStyleV2) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 26:
                ((Integer) obj2).intValue();
                c0.b((w) obj5, (k0) obj4, (Function0) obj3, (m) obj, j.t(i3 | 1));
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                t0.v((c1) obj5, (Function1) obj4, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                y0.j((in.swiggy.android.widget.rig.compose.kit.l) obj4, (String) obj5, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                y0.d((r1) obj5, (k0) obj4, (Function0) obj3, (m) obj, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(in.swiggy.android.widget.label.compose.f fVar, Function0 function0, q qVar, int i2, int i3) {
        this.f74451a = 1;
        this.f74453d = fVar;
        this.f74454e = function0;
        this.b = qVar;
        this.f74452c = i3;
    }

    public /* synthetic */ a(c2 c2Var, q qVar, kotlin.f fVar, int i2, int i3) {
        this.f74451a = i3;
        this.f74453d = c2Var;
        this.b = qVar;
        this.f74454e = fVar;
        this.f74452c = i2;
    }

    public /* synthetic */ a(f fVar, in.swiggy.android.widget.restaurant.collection.header.compose.kit.d dVar, Function0 function0, int i2) {
        this.f74451a = 22;
        this.f74453d = fVar;
        this.f74454e = dVar;
        this.b = function0;
        this.f74452c = i2;
    }

    public /* synthetic */ a(in.swiggy.android.widget.rig.compose.kit.l lVar, String str, q qVar, int i2) {
        this.f74451a = 28;
        this.f74454e = lVar;
        this.f74453d = str;
        this.b = qVar;
        this.f74452c = i2;
    }

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f74451a = i3;
        this.f74453d = obj;
        this.f74454e = obj2;
        this.b = obj3;
        this.f74452c = i2;
    }

    public /* synthetic */ a(List list, int i2, Function2 function2, q qVar, int i3) {
        this.f74451a = 14;
        this.f74453d = list;
        this.f74452c = i2;
        this.f74454e = function2;
        this.b = qVar;
    }
}
