package in.swiggy.android.widget.menu.cross.sell.compose.factory;

import android.graphics.drawable.GradientDrawable;
import androidx.camera.core.impl.i0;
import androidx.concurrent.futures.q;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import com.swiggy.presentation.food.v2.AddButtonIcon;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dagger.o8;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.v;
import in.swiggy.android.widget.dish.compose.kit.DishCartMutation;
import in.swiggy.android.widget.dish.compose.kit.n0;
import in.swiggy.android.widget.dish.compose.kit.u;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellDietaryType;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellDishBadge;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellGradientOrientation;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellHeaderVersion;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellPointerSide;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellVariant;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.j;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.k;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.l;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.p;
import in.swiggy.android.widget.menu.cross.sell.compose.kit.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends o {
    public static final float K = 0.11666667f;
    public static final float L = 0.033333335f;
    public String A;
    public MenuCrossSellPointerSide B;
    public int C;
    public Float D;
    public boolean E;
    public boolean F;
    public String G;
    public h H;
    public final LinkedHashMap I;
    public final io.reactivex.disposables.a J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75068a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o8 f75069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.f f75070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i0 f75071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2 f75072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.f f75073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f75074h = i.a(Boolean.TRUE);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f75075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public q0 f75076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f75077k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h0 f75078l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f75079m;
    public final e0 n;
    public final q0 o;
    public final e0 p;
    public final q q;
    public final LinkedHashMap r;
    public final LinkedHashSet s;
    public in.swiggy.android.tejas.feature.menu.crossSell.model.a t;
    public boolean u;
    public in.swiggy.android.widget.compose.kit.h v;
    public Map w;
    public boolean x;
    public List y;
    public String z;

    public d(in.swiggy.android.analytics.interfaces.a aVar, String str, o8 o8Var, in.swiggy.android.commonsui.utils.dls.f fVar, i0 i0Var, io.reactivex.internal.disposables.a aVar2, b2 b2Var, in.swiggy.android.commonsui.utils.dls.f fVar2) {
        this.f75068a = aVar;
        this.b = str;
        this.f75069c = o8Var;
        this.f75070d = fVar;
        this.f75071e = i0Var;
        this.f75072f = b2Var;
        this.f75073g = fVar2;
        q0 q0VarA = i.a(x());
        this.f75075i = q0VarA;
        e0 e0VarD = i.d(q0VarA);
        this.f75077k = e0VarD;
        this.f75078l = new h0(e0VarD, new MenuCrossSellController$itemSlot$1(1, this, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new MenuCrossSellController$itemSlot$2(0, this, d.class, "onImpression", "onImpression()V", 0), new v(0.5f, null, 5), null, null, false, null, null, null, null, null, null, null, null, null, 65520);
        q0 q0VarA2 = i.a(null);
        this.f75079m = q0VarA2;
        this.n = i.d(q0VarA2);
        q0 q0VarA3 = i.a(new g(null, 7));
        this.o = q0VarA3;
        this.p = i.d(q0VarA3);
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.q = n.a(kotlin.coroutines.g.c(w1VarD, m.f88127a.f87714d));
        this.r = new LinkedHashMap();
        this.s = new LinkedHashSet();
        this.v = new in.swiggy.android.widget.compose.kit.h(0, 0, null, false, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554431);
        this.w = p0.c();
        this.y = EmptyList.f87280a;
        this.B = MenuCrossSellPointerSide.LEFT;
        this.E = true;
        this.I = new LinkedHashMap();
        io.reactivex.disposables.a aVar3 = new io.reactivex.disposables.a();
        this.J = aVar3;
        aVar2.b(aVar3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004b, code lost:
    
        if (r1.equals("text_color_med_emphasis") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006c, code lost:
    
        if (r1.equals("text_color_medium_emphasis") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0071, code lost:
    
        return in.swiggy.android.dls.textview.TextColor.TEXT_COLOR_MED_EMPHASIS;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TextColor H(String str, TextColor textColor) {
        String lowerCase;
        String string;
        if (str == null || (string = StringsKt.u0(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1940112555:
                    if (lowerCase.equals("color_positive")) {
                        return TextColor.COLOR_POSITIVE;
                    }
                    break;
                case -1532731240:
                    break;
                case -1104656971:
                    if (lowerCase.equals("text_color_low_emphasis")) {
                        return TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    break;
                case -817114842:
                    if (lowerCase.equals("color_primary")) {
                        return TextColor.COLOR_PRIMARY;
                    }
                    break;
                case -747140547:
                    break;
                case 496955787:
                    if (lowerCase.equals("text_color_high_emphasis")) {
                        return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    }
                    break;
                case 1770335077:
                    if (lowerCase.equals("text_color_highest_emphasis")) {
                        return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    }
                    break;
                case 1892685528:
                    if (lowerCase.equals("color_highlight")) {
                        return TextColor.COLOR_HIGHLIGHT;
                    }
                    break;
            }
        }
        return textColor;
    }

    public static TextStyleV2 I(LabelFont labelFont, TextStyleV2 textStyleV2) {
        switch (labelFont == null ? -1 : c.f75067c[labelFont.ordinal()]) {
            case 1:
                return TextStyleV2.HERO_NEUTRAL_BLACK;
            case 2:
                return TextStyleV2.HERO_NEUTRAL_BOLD;
            case 3:
                return TextStyleV2.HEADER1_NEUTRAL_BLACK;
            case 4:
                return TextStyleV2.HEADER1_NEUTRAL_BOLD;
            case 5:
                return TextStyleV2.HEADER2_NEUTRAL_BLACK;
            case 6:
                return TextStyleV2.HEADER2_NEUTRAL_BOLD;
            case 7:
                return TextStyleV2.SUBHEADING1_NEUTRAL_BLACK;
            case 8:
                return TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
            case 9:
                return TextStyleV2.BODY1_NEUTRAL_BLACK;
            case 10:
                return TextStyleV2.BODY1_NEUTRAL_BOLD;
            case 11:
                return TextStyleV2.BODY1_NEUTRAL_MEDIUM;
            case 12:
                return TextStyleV2.BODY1_NEUTRAL_REGULAR;
            case 13:
                return TextStyleV2.BODY2_NEUTRAL_BOLD;
            case 14:
                return TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            case 15:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 16:
                return TextStyleV2.BODY3_NEUTRAL_REGULAR;
            case 17:
                return TextStyleV2.BODY3_NEUTRAL_BOLD;
            case 18:
                return TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return TextStyleV2.BODY3_NEUTRAL_REGULAR;
            case 20:
                return TextStyleV2.OVERLINE_NEUTRAL_BLACK;
            case 21:
                return TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            case 22:
                return TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            case 23:
                return TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
            case 24:
                return TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
            default:
                return textStyleV2;
        }
    }

    public final void A(String str, String str2, int i2, int i3, String str3, int i4, int i5, int i6, boolean z, String str4, boolean z2) {
        a aVar;
        str.getClass();
        str2.getClass();
        q0 q0Var = this.f75079m;
        if (i3 <= 0 || (i2 > 0 && !z2)) {
            if (i2 <= 0 || i3 > 0) {
                return;
            }
            h hVar = this.H;
            if (Intrinsics.e(hVar != null ? hVar.f75086a : null, str)) {
                this.H = null;
            }
            f fVar = (f) q0Var.getValue();
            if (Intrinsics.e(fVar != null ? fVar.f75081a : null, str)) {
                v(true);
                return;
            }
            return;
        }
        f fVar2 = (f) q0Var.getValue();
        if (Intrinsics.e(fVar2 != null ? fVar2.f75081a : null, str)) {
            return;
        }
        MenuCrossSellPointerSide menuCrossSellPointerSide = i5 % 2 == 0 ? MenuCrossSellPointerSide.LEFT : MenuCrossSellPointerSide.RIGHT;
        if (i6 <= 2) {
            aVar = new a(menuCrossSellPointerSide, null);
        } else {
            if (i6 < 1) {
                i6 = 1;
            }
            float fD = (r.d(i5, 0, i6 - 1) + 0.5f) / i6;
            float f2 = K;
            float f3 = L;
            aVar = new a(menuCrossSellPointerSide, Float.valueOf(r.c(fD, f2 - f3, (1.0f - f2) + f3)));
        }
        this.B = aVar.f75064a;
        this.D = aVar.b;
        this.E = z;
        boolean z3 = !z;
        this.F = z3;
        this.H = new h(str, str2, str3, true, i4, str4, z3);
        g();
    }

    public final e C(f fVar) {
        q0 q0Var = this.f75076j;
        c2 c2Var = q0Var != null ? (c2) q0Var.getValue() : null;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.r rVar = c2Var instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.r ? (in.swiggy.android.widget.menu.cross.sell.compose.kit.r) c2Var : null;
        if (rVar == null) {
            return null;
        }
        q0 q0VarA = i.a(this.f75074h.getValue());
        q0 q0VarA2 = i.a(Boolean.TRUE);
        String str = rVar.f75145c;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.n nVar = rVar.f75146d;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.o oVar = rVar.f75147e;
        List list = rVar.f75148f;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = rVar.f75151i;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = rVar.f75152j;
        str.getClass();
        nVar.getClass();
        oVar.getClass();
        list.getClass();
        aVar.getClass();
        aVar2.getClass();
        return new e(fVar, new h0(i.a(new in.swiggy.android.widget.menu.cross.sell.compose.kit.r(str, nVar, oVar, list, q0VarA, q0VarA2, aVar, aVar2)), null, null, null, null, null, true, null, null, null, null, null, null, null, null, null, 65470));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0158  */
    /* JADX WARN: Code duplicated, block: B:103:0x0160  */
    /* JADX WARN: Code duplicated, block: B:105:0x0167  */
    /* JADX WARN: Code duplicated, block: B:108:0x0176  */
    /* JADX WARN: Code duplicated, block: B:109:0x0179  */
    /* JADX WARN: Code duplicated, block: B:112:0x0183  */
    /* JADX WARN: Code duplicated, block: B:115:0x018a  */
    /* JADX WARN: Code duplicated, block: B:117:0x018d  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01da  */
    /* JADX WARN: Code duplicated, block: B:143:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:154:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:155:0x0202  */
    /* JADX WARN: Code duplicated, block: B:158:0x0209  */
    /* JADX WARN: Code duplicated, block: B:159:0x020e  */
    /* JADX WARN: Code duplicated, block: B:170:0x022c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0248  */
    /* JADX WARN: Code duplicated, block: B:182:0x024d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0250  */
    /* JADX WARN: Code duplicated, block: B:185:0x025a  */
    /* JADX WARN: Code duplicated, block: B:191:0x0269  */
    /* JADX WARN: Code duplicated, block: B:197:0x027c  */
    /* JADX WARN: Code duplicated, block: B:200:0x028a  */
    /* JADX WARN: Code duplicated, block: B:201:0x028d  */
    /* JADX WARN: Code duplicated, block: B:204:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:205:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:208:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:209:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:212:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:219:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:226:0x0302  */
    /* JADX WARN: Code duplicated, block: B:230:0x0309  */
    /* JADX WARN: Code duplicated, block: B:238:0x0336  */
    /* JADX WARN: Code duplicated, block: B:239:0x033b  */
    /* JADX WARN: Code duplicated, block: B:242:0x034c  */
    /* JADX WARN: Code duplicated, block: B:244:0x034f  */
    /* JADX WARN: Code duplicated, block: B:246:0x0352  */
    /* JADX WARN: Code duplicated, block: B:248:0x0355  */
    /* JADX WARN: Code duplicated, block: B:251:0x035c  */
    /* JADX WARN: Code duplicated, block: B:252:0x035f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0362  */
    /* JADX WARN: Code duplicated, block: B:259:0x0377  */
    /* JADX WARN: Code duplicated, block: B:265:0x038d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0395  */
    /* JADX WARN: Code duplicated, block: B:271:0x039c  */
    /* JADX WARN: Code duplicated, block: B:273:0x039f  */
    /* JADX WARN: Code duplicated, block: B:274:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:279:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:281:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:287:0x03de  */
    /* JADX WARN: Code duplicated, block: B:289:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:290:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:293:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:294:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:297:0x0402  */
    /* JADX WARN: Code duplicated, block: B:298:0x040d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058 A[EDGE_INSN: B:29:0x0058->B:30:0x005a BREAK  A[LOOP:0: B:16:0x002f->B:448:0x002f]] */
    /* JADX WARN: Code duplicated, block: B:301:0x041d  */
    /* JADX WARN: Code duplicated, block: B:302:0x0420  */
    /* JADX WARN: Code duplicated, block: B:305:0x042a  */
    /* JADX WARN: Code duplicated, block: B:311:0x043e  */
    /* JADX WARN: Code duplicated, block: B:314:0x0448  */
    /* JADX WARN: Code duplicated, block: B:317:0x049d  */
    /* JADX WARN: Code duplicated, block: B:365:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:370:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:373:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:375:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:376:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:379:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:382:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:383:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:385:0x060b  */
    /* JADX WARN: Code duplicated, block: B:386:0x060e  */
    /* JADX WARN: Code duplicated, block: B:388:0x0619  */
    /* JADX WARN: Code duplicated, block: B:392:0x0626  */
    /* JADX WARN: Code duplicated, block: B:395:0x062f  */
    /* JADX WARN: Code duplicated, block: B:398:0x0638  */
    /* JADX WARN: Code duplicated, block: B:400:0x064e  */
    /* JADX WARN: Code duplicated, block: B:403:0x0666 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:404:0x0668  */
    /* JADX WARN: Code duplicated, block: B:406:0x066c  */
    /* JADX WARN: Code duplicated, block: B:409:0x0673  */
    /* JADX WARN: Code duplicated, block: B:411:0x0677  */
    /* JADX WARN: Code duplicated, block: B:413:0x0682  */
    /* JADX WARN: Code duplicated, block: B:415:0x0686  */
    /* JADX WARN: Code duplicated, block: B:417:0x068b  */
    /* JADX WARN: Code duplicated, block: B:419:0x0690  */
    /* JADX WARN: Code duplicated, block: B:420:0x0693  */
    /* JADX WARN: Code duplicated, block: B:423:0x0698 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:427:0x06a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:428:0x06a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:430:0x06a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:431:0x06aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:433:0x06af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:434:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:435:0x06b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:436:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:437:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:441:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:454:0x0358 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0124  */
    /* JADX WARN: Code duplicated, block: B:95:0x0127  */
    /* JADX WARN: Code duplicated, block: B:98:0x0154  */
    public final void D() {
        boolean z;
        boolean z2;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.q qVar;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.q qVar2;
        TextInfoV2 textInfoV2C;
        String title;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.q qVar3;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.q qVar4;
        String str;
        int size;
        int i2;
        String strE;
        String str2;
        l jVar;
        MenuCrossSellVariant menuCrossSellVariant;
        int i3;
        int i4;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.o oVar;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.r rVar;
        q0 q0Var;
        int i5;
        MenuCrossSellVariant menuCrossSellVariant2;
        String str3;
        MenuCrossSellDietaryType menuCrossSellDietaryType;
        MenuCrossSellDishBadge menuCrossSellDishBadge;
        MenuCrossSellDishBadge menuCrossSellDishBadge2;
        String str4;
        String strH;
        String str5;
        String strH2;
        String str6;
        String str7;
        p pVar;
        String str8;
        String str9;
        boolean z3;
        boolean z4;
        int i6;
        int iB;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.a aVar;
        AddButtonConfiguration addButtonConfiguration;
        String text;
        AddButtonConfiguration addButtonConfiguration2;
        Integer icon;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.m mVar;
        String str10;
        String str11;
        p pVar2;
        String str12;
        String str13;
        MenuCrossSellDishBadge menuCrossSellDishBadge3;
        String str14;
        char c2;
        MenuItem menuItem;
        RatingsPresentationConfig ratingsPresentationConfig;
        String strM;
        String str15;
        boolean z5;
        String strI;
        int i7;
        String str16;
        GridDishFirstDietaryType gridDishFirstDietaryType;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        GridDishFirstDietaryType gridDishFirstDietaryType2;
        String strD;
        List colors;
        GradientDrawable.Orientation gradientDirection;
        String ratingIconColor;
        String ratingTextColor;
        String ratingCountTextColor;
        boolean z6;
        AddButtonConfiguration addButtonConfiguration3;
        boolean z7;
        LinkedHashMap linkedHashMap;
        Object objA;
        Integer icon2;
        LinearGradientWithOrientation bgGradient;
        LinearGradientWithOrientation bgGradient2;
        RatingsPresentationConfig ratingsPresentationConfig2;
        String str24;
        String str25;
        List colors2;
        GradientDrawable.Orientation gradientDirection2;
        int i8;
        MenuCrossSellGradientOrientation menuCrossSellGradientOrientation;
        String ratingIconColor2;
        String ratingTextColor2;
        String ratingCountTextColor2;
        TextStyleV2 textStyleV2L0;
        TextStyleV2 textStyleV2L1;
        boolean z8;
        LabelFont ratingCountFontName;
        DlsFontV2 dlsFontV2B0;
        LabelFont ratingFontName;
        DlsFontV2 dlsFontV2B1;
        LinearGradientWithOrientation bgGradient3;
        LinearGradientWithOrientation bgGradient4;
        String string;
        String str26;
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2 = this.t;
        if (aVar2 == null) {
            return;
        }
        q0 q0Var2 = this.f75079m;
        if (q0Var2.getValue() == null) {
            return;
        }
        boolean zY = y(aVar2);
        boolean z9 = true;
        if (!zY) {
            z = false;
            break;
        }
        List list = this.y;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                MenuItem menuItem2 = ((ListingMenuItem) it.next()).getMenuItem();
                String str27 = menuItem2.rating;
                if (str27 != null && !StringsKt.T(str27) && (str26 = menuItem2.ratingCountV2) != null && !StringsKt.T(str26)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        List list2 = this.y;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it2 = list2.iterator();
        while (true) {
            String strB0 = "";
            if (!it2.hasNext()) {
                in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar3 = aVar2;
                q0 q0Var3 = q0Var2;
                List listW0 = CollectionsKt.w0(arrayList, 2);
                boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) ((in.swiggy.android.repositories.interfaces.b) this.f75070d.b)).b("cross_sell_variant", "1").equals(APIConstants.AUTH_OUTSIDE_PAYU);
                int i9 = (zY || !zEquals || arrayList.size() <= 3) ? 1 : 2;
                if (arrayList.isEmpty()) {
                    z2 = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z2 = false;
                        } else if (((in.swiggy.android.widget.menu.cross.sell.compose.kit.m) it3.next()).f75114h != null) {
                            z2 = true;
                        }
                    }
                }
                boolean z10 = this.F;
                MenuCrossSellHeaderVersion menuCrossSellHeaderVersion = (z10 || aVar3.b().i() == null) ? MenuCrossSellHeaderVersion.V1 : MenuCrossSellHeaderVersion.V2;
                MenuCrossSellHeaderVersion menuCrossSellHeaderVersion2 = menuCrossSellHeaderVersion;
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    String str28 = ((in.swiggy.android.widget.menu.cross.sell.compose.kit.m) it4.next()).f75116j;
                    if (str28 != null) {
                        arrayList2.add(str28);
                    }
                }
                List listW1 = CollectionsKt.w0(arrayList2, 2);
                f fVar = (f) q0Var3.getValue();
                String str29 = fVar != null ? fVar.f75081a : null;
                String str30 = "menu_cross_sell_" + str29 + "_" + this.C;
                if (!z10) {
                    TextInfoV2 textInfoV2I = aVar3.b().i();
                    if (textInfoV2I != null) {
                        String title2 = textInfoV2I.getTitle();
                        if (title2 == null) {
                            title2 = "";
                        }
                        qVar2 = new in.swiggy.android.widget.menu.cross.sell.compose.kit.q(H(textInfoV2I.getColor(), TextColor.TEXT_COLOR_HIGH_EMPHASIS), I(textInfoV2I.getFont(), TextStyleV2.BODY1_NEUTRAL_MEDIUM), title2);
                    } else {
                        qVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.q(TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, aVar3.b().h());
                    }
                    if (z10 && (textInfoV2C = aVar3.b().c()) != null) {
                        title = textInfoV2C.getTitle();
                        if (title == null) {
                            qVar3 = null;
                        } else {
                            if (StringsKt.T(title)) {
                                title = null;
                            }
                            if (title != null) {
                                qVar3 = new in.swiggy.android.widget.menu.cross.sell.compose.kit.q(H(textInfoV2C.getColor(), TextColor.TEXT_COLOR_MED_EMPHASIS), I(textInfoV2C.getFont(), TextStyleV2.OVERLINE_NEUTRAL_MEDIUM), title);
                            } else {
                                qVar3 = null;
                            }
                        }
                        qVar4 = qVar3;
                    } else {
                        qVar4 = null;
                    }
                    if (z10) {
                        str3 = this.A;
                        if (str3 == null) {
                            str = str3;
                        }
                        if (z10) {
                            i2 = 0;
                        } else {
                            size = arrayList.size() - listW0.size();
                            if (size < 0) {
                                size = 0;
                            }
                            i2 = size;
                        }
                        strE = aVar3.b().e();
                        if (strE != null || StringsKt.T(strE)) {
                            str2 = null;
                        } else {
                            str2 = strE;
                        }
                        if (listW1.size() >= 2) {
                            jVar = new j((String) listW1.get(0), (String) listW1.get(1));
                        } else {
                            jVar = k.f75107a;
                        }
                        in.swiggy.android.widget.menu.cross.sell.compose.kit.n nVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.n(menuCrossSellHeaderVersion2, qVar2, qVar4, str, i2, str2, jVar, this.B, this.D, this.E, z10);
                        if (zY) {
                            if (z) {
                                i5 = 175;
                            } else {
                                i5 = 153;
                            }
                            int i10 = i5;
                            if (zEquals) {
                                menuCrossSellVariant2 = MenuCrossSellVariant.TWO;
                            } else {
                                menuCrossSellVariant2 = MenuCrossSellVariant.ONE;
                            }
                            oVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.o(menuCrossSellVariant2, 1, i10, i10 + 12, true);
                        } else {
                            if (zEquals) {
                                menuCrossSellVariant = MenuCrossSellVariant.TWO;
                            } else {
                                menuCrossSellVariant = MenuCrossSellVariant.ONE;
                            }
                            MenuCrossSellVariant menuCrossSellVariant3 = menuCrossSellVariant;
                            if (z2) {
                                i3 = 136;
                            } else {
                                i3 = 124;
                            }
                            if (!zEquals && i9 == 1 && z2) {
                                i4 = 130;
                            } else if (!zEquals && i9 == 1) {
                                i4 = 118;
                            } else if (!zEquals && z2) {
                                i4 = 280;
                            } else if (zEquals) {
                                i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                            } else if (z2) {
                                i4 = 144;
                            } else {
                                i4 = 132;
                            }
                            oVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.o(menuCrossSellVariant3, i9, i3, i4, false);
                        }
                        rVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.r(str30, nVar, oVar, arrayList, i.d(this.f75074h));
                        q0 q0Var4 = this.f75075i;
                        q0Var4.getClass();
                        q0Var4.l(null, rVar);
                        q0Var = this.f75076j;
                        if (q0Var != null) {
                            q0Var.l(null, rVar);
                            return;
                        }
                        return;
                    }
                    strB0 = CollectionsKt.b0(listW0, null, null, null, new in.swiggy.android.widget.meals.compose.factory.f(3), 31);
                    str = strB0;
                    if (z10) {
                        i2 = 0;
                    } else {
                        size = arrayList.size() - listW0.size();
                        if (size < 0) {
                            size = 0;
                        }
                        i2 = size;
                    }
                    strE = aVar3.b().e();
                    if (strE != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                    if (listW1.size() >= 2) {
                        jVar = new j((String) listW1.get(0), (String) listW1.get(1));
                    } else {
                        jVar = k.f75107a;
                    }
                    in.swiggy.android.widget.menu.cross.sell.compose.kit.n nVar2 = new in.swiggy.android.widget.menu.cross.sell.compose.kit.n(menuCrossSellHeaderVersion2, qVar2, qVar4, str, i2, str2, jVar, this.B, this.D, this.E, z10);
                    if (zY) {
                        if (z) {
                            i5 = 175;
                        } else {
                            i5 = 153;
                        }
                        int i11 = i5;
                        if (zEquals) {
                            menuCrossSellVariant2 = MenuCrossSellVariant.TWO;
                        } else {
                            menuCrossSellVariant2 = MenuCrossSellVariant.ONE;
                        }
                        oVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.o(menuCrossSellVariant2, 1, i11, i11 + 12, true);
                    } else {
                        if (zEquals) {
                            menuCrossSellVariant = MenuCrossSellVariant.TWO;
                        } else {
                            menuCrossSellVariant = MenuCrossSellVariant.ONE;
                        }
                        MenuCrossSellVariant menuCrossSellVariant4 = menuCrossSellVariant;
                        if (z2) {
                            i3 = 136;
                        } else {
                            i3 = 124;
                        }
                        if (!zEquals) {
                            if (!zEquals) {
                                if (!zEquals) {
                                    if (zEquals) {
                                        i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                                    } else if (z2) {
                                        i4 = 144;
                                    } else {
                                        i4 = 132;
                                    }
                                } else if (zEquals) {
                                    i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                                } else if (z2) {
                                    i4 = 144;
                                } else {
                                    i4 = 132;
                                }
                            } else if (!zEquals) {
                                if (zEquals) {
                                    i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                                } else if (z2) {
                                    i4 = 144;
                                } else {
                                    i4 = 132;
                                }
                            } else if (zEquals) {
                                i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                            } else if (z2) {
                                i4 = 144;
                            } else {
                                i4 = 132;
                            }
                        } else if (!zEquals) {
                            if (!zEquals) {
                                if (zEquals) {
                                    i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                                } else if (z2) {
                                    i4 = 144;
                                } else {
                                    i4 = 132;
                                }
                            } else if (zEquals) {
                                i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                            } else if (z2) {
                                i4 = 144;
                            } else {
                                i4 = 132;
                            }
                        } else if (!zEquals) {
                            if (zEquals) {
                                i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                            } else if (z2) {
                                i4 = 144;
                            } else {
                                i4 = 132;
                            }
                        } else if (zEquals) {
                            i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                        } else if (z2) {
                            i4 = 144;
                        } else {
                            i4 = 132;
                        }
                        oVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.o(menuCrossSellVariant4, i9, i3, i4, false);
                    }
                    rVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.r(str30, nVar2, oVar, arrayList, i.d(this.f75074h));
                    q0 q0Var5 = this.f75075i;
                    q0Var5.getClass();
                    q0Var5.l(null, rVar);
                    q0Var = this.f75076j;
                    if (q0Var != null) {
                        q0Var.l(null, rVar);
                        return;
                    }
                    return;
                }
                qVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.q(TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, "Suggested pairings for");
                qVar2 = qVar;
                if (z10) {
                    qVar4 = null;
                } else {
                    title = textInfoV2C.getTitle();
                    if (title == null) {
                        qVar3 = null;
                    } else {
                        if (StringsKt.T(title)) {
                            title = null;
                        }
                        if (title != null) {
                            qVar3 = new in.swiggy.android.widget.menu.cross.sell.compose.kit.q(H(textInfoV2C.getColor(), TextColor.TEXT_COLOR_MED_EMPHASIS), I(textInfoV2C.getFont(), TextStyleV2.OVERLINE_NEUTRAL_MEDIUM), title);
                        } else {
                            qVar3 = null;
                        }
                    }
                    qVar4 = qVar3;
                }
                if (z10) {
                    str3 = this.A;
                    if (str3 == null) {
                        str = str3;
                    }
                    if (z10) {
                        i2 = 0;
                    } else {
                        size = arrayList.size() - listW0.size();
                        if (size < 0) {
                            size = 0;
                        }
                        i2 = size;
                    }
                    strE = aVar3.b().e();
                    if (strE != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                    if (listW1.size() >= 2) {
                        jVar = new j((String) listW1.get(0), (String) listW1.get(1));
                    } else {
                        jVar = k.f75107a;
                    }
                    in.swiggy.android.widget.menu.cross.sell.compose.kit.n nVar3 = new in.swiggy.android.widget.menu.cross.sell.compose.kit.n(menuCrossSellHeaderVersion2, qVar2, qVar4, str, i2, str2, jVar, this.B, this.D, this.E, z10);
                    if (zY) {
                        if (z) {
                            i5 = 175;
                        } else {
                            i5 = 153;
                        }
                        int i12 = i5;
                        if (zEquals) {
                            menuCrossSellVariant2 = MenuCrossSellVariant.TWO;
                        } else {
                            menuCrossSellVariant2 = MenuCrossSellVariant.ONE;
                        }
                        oVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.o(menuCrossSellVariant2, 1, i12, i12 + 12, true);
                    } else {
                        if (zEquals) {
                            menuCrossSellVariant = MenuCrossSellVariant.TWO;
                        } else {
                            menuCrossSellVariant = MenuCrossSellVariant.ONE;
                        }
                        MenuCrossSellVariant menuCrossSellVariant5 = menuCrossSellVariant;
                        if (z2) {
                            i3 = 136;
                        } else {
                            i3 = 124;
                        }
                        if (!zEquals) {
                            if (!zEquals) {
                                if (!zEquals) {
                                    if (zEquals) {
                                        i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                                    } else if (z2) {
                                        i4 = 144;
                                    } else {
                                        i4 = 132;
                                    }
                                } else if (zEquals) {
                                    i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                                } else if (z2) {
                                    i4 = 144;
                                } else {
                                    i4 = 132;
                                }
                            } else if (!zEquals) {
                                if (zEquals) {
                                    i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                                } else if (z2) {
                                    i4 = 144;
                                } else {
                                    i4 = 132;
                                }
                            } else if (zEquals) {
                                i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                            } else if (z2) {
                                i4 = 144;
                            } else {
                                i4 = 132;
                            }
                        } else if (!zEquals) {
                            if (!zEquals) {
                                if (zEquals) {
                                    i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                                } else if (z2) {
                                    i4 = 144;
                                } else {
                                    i4 = 132;
                                }
                            } else if (zEquals) {
                                i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                            } else if (z2) {
                                i4 = 144;
                            } else {
                                i4 = 132;
                            }
                        } else if (!zEquals) {
                            if (zEquals) {
                                i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                            } else if (z2) {
                                i4 = 144;
                            } else {
                                i4 = 132;
                            }
                        } else if (zEquals) {
                            i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                        } else if (z2) {
                            i4 = 144;
                        } else {
                            i4 = 132;
                        }
                        oVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.o(menuCrossSellVariant5, i9, i3, i4, false);
                    }
                    rVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.r(str30, nVar3, oVar, arrayList, i.d(this.f75074h));
                    q0 q0Var6 = this.f75075i;
                    q0Var6.getClass();
                    q0Var6.l(null, rVar);
                    q0Var = this.f75076j;
                    if (q0Var != null) {
                        q0Var.l(null, rVar);
                        return;
                    }
                    return;
                }
                strB0 = CollectionsKt.b0(listW0, null, null, null, new in.swiggy.android.widget.meals.compose.factory.f(3), 31);
                str = strB0;
                if (z10) {
                    i2 = 0;
                } else {
                    size = arrayList.size() - listW0.size();
                    if (size < 0) {
                        size = 0;
                    }
                    i2 = size;
                }
                strE = aVar3.b().e();
                if (strE != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                if (listW1.size() >= 2) {
                    jVar = new j((String) listW1.get(0), (String) listW1.get(1));
                } else {
                    jVar = k.f75107a;
                }
                in.swiggy.android.widget.menu.cross.sell.compose.kit.n nVar4 = new in.swiggy.android.widget.menu.cross.sell.compose.kit.n(menuCrossSellHeaderVersion2, qVar2, qVar4, str, i2, str2, jVar, this.B, this.D, this.E, z10);
                if (zY) {
                    if (z) {
                        i5 = 175;
                    } else {
                        i5 = 153;
                    }
                    int i13 = i5;
                    if (zEquals) {
                        menuCrossSellVariant2 = MenuCrossSellVariant.TWO;
                    } else {
                        menuCrossSellVariant2 = MenuCrossSellVariant.ONE;
                    }
                    oVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.o(menuCrossSellVariant2, 1, i13, i13 + 12, true);
                } else {
                    if (zEquals) {
                        menuCrossSellVariant = MenuCrossSellVariant.TWO;
                    } else {
                        menuCrossSellVariant = MenuCrossSellVariant.ONE;
                    }
                    MenuCrossSellVariant menuCrossSellVariant6 = menuCrossSellVariant;
                    if (z2) {
                        i3 = 136;
                    } else {
                        i3 = 124;
                    }
                    if (!zEquals) {
                        if (!zEquals) {
                            if (!zEquals) {
                                if (zEquals) {
                                    i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                                } else if (z2) {
                                    i4 = 144;
                                } else {
                                    i4 = 132;
                                }
                            } else if (zEquals) {
                                i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                            } else if (z2) {
                                i4 = 144;
                            } else {
                                i4 = 132;
                            }
                        } else if (!zEquals) {
                            if (zEquals) {
                                i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                            } else if (z2) {
                                i4 = 144;
                            } else {
                                i4 = 132;
                            }
                        } else if (zEquals) {
                            i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                        } else if (z2) {
                            i4 = 144;
                        } else {
                            i4 = 132;
                        }
                    } else if (!zEquals) {
                        if (!zEquals) {
                            if (zEquals) {
                                i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                            } else if (z2) {
                                i4 = 144;
                            } else {
                                i4 = 132;
                            }
                        } else if (zEquals) {
                            i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                        } else if (z2) {
                            i4 = 144;
                        } else {
                            i4 = 132;
                        }
                    } else if (!zEquals) {
                        if (zEquals) {
                            i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                        } else if (z2) {
                            i4 = 144;
                        } else {
                            i4 = 132;
                        }
                    } else if (zEquals) {
                        i4 = AnalyticsEvent.EVENT_TYPE_LIMIT;
                    } else if (z2) {
                        i4 = 144;
                    } else {
                        i4 = 132;
                    }
                    oVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.o(menuCrossSellVariant6, i9, i3, i4, false);
                }
                rVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.r(str30, nVar4, oVar, arrayList, i.d(this.f75074h));
                q0 q0Var7 = this.f75075i;
                q0Var7.getClass();
                q0Var7.l(null, rVar);
                q0Var = this.f75076j;
                if (q0Var != null) {
                    q0Var.l(null, rVar);
                    return;
                }
                return;
            }
            ListingMenuItem listingMenuItem = (ListingMenuItem) it2.next();
            MenuItem menuItem3 = listingMenuItem.getMenuItem();
            s sVarA = this.f75071e.a(listingMenuItem);
            int i14 = menuItem3.itemLevelDiscount;
            boolean z11 = (i14 == z9 || i14 == 3) ? z9 : false;
            List<ItemLevelOfferTags> list3 = menuItem3.itemLevelOfferTag;
            ItemLevelOfferTags itemLevelOfferTags = list3 != null ? (ItemLevelOfferTags) CollectionsKt.firstOrNull(list3) : null;
            String str31 = menuItem3.mId;
            String str32 = str31 == null ? "" : str31;
            String str33 = menuItem3.mName;
            String str34 = str33 == null ? "" : str33;
            String strR = menuItem3.r();
            if (strR == null) {
                menuCrossSellDietaryType = MenuCrossSellDietaryType.NONE;
            } else {
                int iHashCode = strR.hashCode();
                if (iHashCode != -1986526805) {
                    if (iHashCode != 68581) {
                        if (iHashCode == 84856 && strR.equals(MenuItem.VEG)) {
                            menuCrossSellDietaryType = MenuCrossSellDietaryType.VEG;
                        } else {
                            menuCrossSellDietaryType = MenuCrossSellDietaryType.NONE;
                        }
                    } else if (strR.equals(MenuItem.EGG)) {
                        menuCrossSellDietaryType = MenuCrossSellDietaryType.EGG;
                    } else {
                        menuCrossSellDietaryType = MenuCrossSellDietaryType.NONE;
                    }
                } else if (strR.equals(MenuItem.NON_VEG)) {
                    menuCrossSellDietaryType = MenuCrossSellDietaryType.NON_VEG;
                } else {
                    menuCrossSellDietaryType = MenuCrossSellDietaryType.NONE;
                }
            }
            MenuCrossSellDietaryType menuCrossSellDietaryType2 = menuCrossSellDietaryType;
            int i15 = menuItem3.itemLevelDiscount;
            if (i15 == z9) {
                menuCrossSellDishBadge = MenuCrossSellDishBadge.B1G1;
            } else if (i15 == 3) {
                menuCrossSellDishBadge = MenuCrossSellDishBadge.B2G1;
            } else {
                if (!Intrinsics.e(menuItem3.isBestSeller, Boolean.TRUE)) {
                    RibbonData ribbonData = menuItem3.ribbonData;
                    if (!x.q(ribbonData != null ? ribbonData.mText : null, "bestseller", z9)) {
                        menuCrossSellDishBadge2 = null;
                    }
                    if (itemLevelOfferTags == null) {
                        str4 = null;
                    } else {
                        if (z11) {
                            itemLevelOfferTags = null;
                        }
                        if (itemLevelOfferTags != null) {
                            string = StringsKt.u0(CollectionsKt.b0(kotlin.collections.x.v(new String[]{itemLevelOfferTags.getTitle(), itemLevelOfferTags.getSubTitle()}), " ", null, null, null, 62)).toString();
                            if (StringsKt.T(string)) {
                                string = null;
                            }
                            str4 = string;
                        } else {
                            str4 = null;
                        }
                    }
                    if (menuItem3.u()) {
                        strH = menuItem3.f();
                    } else {
                        strH = menuItem3.h();
                    }
                    str5 = strH;
                    strH2 = menuItem3.h();
                    if (menuItem3.u()) {
                        str6 = strH2;
                    } else {
                        str6 = null;
                    }
                    str7 = menuItem3.rating;
                    if (str7 == null) {
                        pVar = null;
                    } else {
                        if (StringsKt.T(str7)) {
                            str7 = null;
                        }
                        if (str7 != null) {
                            ratingsPresentationConfig2 = menuItem3.ratingsPresentationConfig;
                            String strZ = StringsKt.Z(str7, ".0");
                            str24 = menuItem3.ratingCountV2;
                            if (str24 != null || StringsKt.T(str24)) {
                                str25 = null;
                            } else {
                                str25 = str24;
                            }
                            if (ratingsPresentationConfig2 != null || (bgGradient4 = ratingsPresentationConfig2.getBgGradient()) == null) {
                                colors2 = null;
                            } else {
                                colors2 = bgGradient4.getColors();
                            }
                            if (colors2 == null) {
                                colors2 = EmptyList.f87280a;
                            }
                            List list4 = colors2;
                            if (ratingsPresentationConfig2 != null || (bgGradient3 = ratingsPresentationConfig2.getBgGradient()) == null) {
                                gradientDirection2 = null;
                            } else {
                                gradientDirection2 = bgGradient3.getGradientDirection();
                            }
                            if (gradientDirection2 == null) {
                                i8 = -1;
                            } else {
                                i8 = c.f75066a[gradientDirection2.ordinal()];
                            }
                            switch (i8) {
                                case 1:
                                    menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.RIGHT_LEFT;
                                    break;
                                case 2:
                                    menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.TOP_BOTTOM;
                                    break;
                                case 3:
                                    menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.BOTTOM_TOP;
                                    break;
                                case 4:
                                    menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.TOP_LEFT_BOTTOM_RIGHT;
                                    break;
                                case 5:
                                    menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.TOP_RIGHT_BOTTOM_LEFT;
                                    break;
                                case 6:
                                    menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.BOTTOM_RIGHT_TOP_LEFT;
                                    break;
                                case 7:
                                    menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.BOTTOM_LEFT_TOP_RIGHT;
                                    break;
                                default:
                                    menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.LEFT_RIGHT;
                                    break;
                            }
                            MenuCrossSellGradientOrientation menuCrossSellGradientOrientation2 = menuCrossSellGradientOrientation;
                            if (ratingsPresentationConfig2 != null) {
                                ratingIconColor2 = ratingsPresentationConfig2.getRatingIconColor();
                            } else {
                                ratingIconColor2 = null;
                            }
                            TextColor textColorC = in.swiggy.android.dlsutils.e.c(ratingIconColor2, "color_positive");
                            if (ratingsPresentationConfig2 != null) {
                                ratingTextColor2 = ratingsPresentationConfig2.getRatingTextColor();
                            } else {
                                ratingTextColor2 = null;
                            }
                            TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(ratingTextColor2, "text_color_high_emphasis");
                            if (ratingsPresentationConfig2 != null) {
                                ratingCountTextColor2 = ratingsPresentationConfig2.getRatingCountTextColor();
                            } else {
                                ratingCountTextColor2 = null;
                            }
                            TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(ratingCountTextColor2, "text_color_high_emphasis");
                            if (ratingsPresentationConfig2 != null || (ratingFontName = ratingsPresentationConfig2.getRatingFontName()) == null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(ratingFontName, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                                textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                            }
                            TextStyleV2 textStyleV2 = textStyleV2L0;
                            if (ratingsPresentationConfig2 != null || (ratingCountFontName = ratingsPresentationConfig2.getRatingCountFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(ratingCountFontName, null)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                            }
                            TextStyleV2 textStyleV3 = textStyleV2L1;
                            if (ratingsPresentationConfig2 != null) {
                                z8 = z9;
                            } else {
                                z8 = false;
                            }
                            pVar = new p(strZ, str25, list4, menuCrossSellGradientOrientation2, textColorC, textColorC2, textColorC3, textStyleV2, textStyleV3, z8);
                        } else {
                            pVar = null;
                        }
                    }
                    str8 = menuItem3.mImagePath;
                    if (str8 != null || StringsKt.T(str8)) {
                        str9 = null;
                    } else {
                        str9 = str8;
                    }
                    if (listingMenuItem.getRestaurant().q() || !menuItem3.mIsInStock) {
                        z3 = false;
                    } else {
                        z3 = z9;
                    }
                    z4 = !listingMenuItem.getRestaurant().q();
                    if (sVarA != null) {
                        i6 = 136;
                    } else {
                        i6 = 124;
                    }
                    iB = this.f75069c.b(menuItem3, listingMenuItem.getRestaurant());
                    addButtonConfiguration = listingMenuItem.getAddButtonConfiguration();
                    if (addButtonConfiguration != null) {
                        text = addButtonConfiguration.getText();
                    } else {
                        text = null;
                    }
                    addButtonConfiguration2 = listingMenuItem.getAddButtonConfiguration();
                    if (addButtonConfiguration2 != null) {
                        icon = addButtonConfiguration2.getIcon();
                    } else {
                        icon = null;
                    }
                    aVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.a(text, icon);
                    mVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.m(str32, str34, menuCrossSellDietaryType2, menuCrossSellDishBadge2, str4, str5, str6, sVarA, pVar, str9, z3, iB, aVar, z4, i6, null);
                    str10 = str32;
                    str11 = str6;
                    pVar2 = pVar;
                    str12 = str9;
                    str13 = str34;
                    menuCrossSellDishBadge3 = menuCrossSellDishBadge2;
                    str14 = str4;
                    if (zY) {
                        menuItem = listingMenuItem.getMenuItem();
                        ratingsPresentationConfig = menuItem.ratingsPresentationConfig;
                        strM = menuItem.m();
                        if (strM != null || menuItem.mIsInStock || StringsKt.T(strM)) {
                            str15 = null;
                        } else {
                            str15 = strM;
                        }
                        if (listingMenuItem.getRestaurant().q() || !menuItem.mIsInStock) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        String str35 = menuItem.mName;
                        strB0 = str35 != null ? str35 : "";
                        if (strB0.length() > 10 && !StringsKt.L(kotlin.text.b0.I(10, strB0), SafeJsonPrimitive.NULL_CHAR)) {
                            strB0 = w.m(kotlin.text.b0.I(10, strB0), " ", kotlin.text.b0.D(10, strB0));
                        }
                        if (menuItem.u()) {
                            strI = menuItem.g();
                        } else {
                            strI = menuItem.i();
                        }
                        i7 = c.b[menuCrossSellDietaryType2.ordinal()];
                        str16 = strI;
                        if (i7 != 1) {
                            gridDishFirstDietaryType = GridDishFirstDietaryType.VEG;
                        } else if (i7 != 2) {
                            gridDishFirstDietaryType = GridDishFirstDietaryType.NON_VEG;
                        } else if (i7 != 3) {
                            gridDishFirstDietaryType = GridDishFirstDietaryType.EGG;
                        } else {
                            if (i7 == 4) {
                                androidx.work.impl.model.p.j();
                                return;
                            }
                            gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
                        }
                        str17 = menuItem.imageOverlayText;
                        if (str17 != null || StringsKt.T(str17)) {
                            str18 = str12;
                            str19 = null;
                        } else {
                            str19 = str17;
                            str18 = str12;
                        }
                        str20 = menuItem.rating;
                        if (str20 != null || StringsKt.T(str20)) {
                            str21 = str16;
                            str22 = null;
                        } else {
                            str22 = str20;
                            str21 = str16;
                        }
                        str23 = menuItem.ratingCountV2;
                        if (str23 == null) {
                            gridDishFirstDietaryType2 = gridDishFirstDietaryType;
                            strD = null;
                        } else {
                            if (StringsKt.T(str23)) {
                                str23 = null;
                            }
                            if (str23 != null) {
                                strD = w.D("(", str23, ")");
                                gridDishFirstDietaryType2 = gridDishFirstDietaryType;
                            } else {
                                gridDishFirstDietaryType2 = gridDishFirstDietaryType;
                                strD = null;
                            }
                        }
                        if (ratingsPresentationConfig != null || (bgGradient2 = ratingsPresentationConfig.getBgGradient()) == null) {
                            colors = null;
                        } else {
                            colors = bgGradient2.getColors();
                        }
                        if (colors == null) {
                            colors = EmptyList.f87280a;
                        }
                        if (ratingsPresentationConfig != null || (bgGradient = ratingsPresentationConfig.getBgGradient()) == null || (gradientDirection = bgGradient.getGradientDirection()) == null) {
                            gradientDirection = GradientDrawable.Orientation.TOP_BOTTOM;
                        }
                        if (ratingsPresentationConfig != null) {
                            ratingIconColor = ratingsPresentationConfig.getRatingIconColor();
                        } else {
                            ratingIconColor = null;
                        }
                        TextColor textColorC4 = in.swiggy.android.dlsutils.e.c(ratingIconColor, "color_positive");
                        if (ratingsPresentationConfig != null) {
                            ratingTextColor = ratingsPresentationConfig.getRatingTextColor();
                        } else {
                            ratingTextColor = null;
                        }
                        TextColor textColorC5 = in.swiggy.android.dlsutils.e.c(ratingTextColor, "text_color_high_emphasis");
                        if (ratingsPresentationConfig != null) {
                            ratingCountTextColor = ratingsPresentationConfig.getRatingCountTextColor();
                        } else {
                            ratingCountTextColor = null;
                        }
                        TextColor textColorC6 = in.swiggy.android.dlsutils.e.c(ratingCountTextColor, "text_color_high_emphasis");
                        TextStyleV2 textStyleV4 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                        TextStyleV2 textStyleV5 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                        if (ratingsPresentationConfig != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        boolean z12 = !z5;
                        addButtonConfiguration3 = listingMenuItem.getAddButtonConfiguration();
                        if (addButtonConfiguration3 != null) {
                            icon2 = addButtonConfiguration3.getIcon();
                            int i16 = AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT.INSTANCE.f27073a;
                            if (icon2 == null && icon2.intValue() == i16) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                        } else {
                            z7 = false;
                        }
                        linkedHashMap = this.I;
                        objA = linkedHashMap.get(str10);
                        if (objA == null) {
                            objA = i.a(Integer.valueOf(iB));
                            linkedHashMap.put(str10, objA);
                        }
                        ((q0) ((c0) objA)).l(null, Integer.valueOf(iB));
                        c2 = '\n';
                        mVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.m(str10, str13, menuCrossSellDietaryType2, menuCrossSellDishBadge3, str14, str5, str11, sVarA, pVar2, str18, z3, iB, aVar, z4, i6, new in.swiggy.android.widget.grid.dish.first.compose.kit.m(strB0, str5, str21, str11, gridDishFirstDietaryType2, str18, str19, str22, strD, colors, gradientDirection, textColorC4, textColorC5, textColorC6, textStyleV4, textStyleV5, z6, null, z, z5, z12, z7, str15, (kotlinx.coroutines.flow.p0) objA, 4));
                    } else {
                        c2 = '\n';
                    }
                    arrayList.add(mVar);
                    aVar2 = aVar2;
                    q0Var2 = q0Var2;
                    z9 = true;
                }
                menuCrossSellDishBadge = MenuCrossSellDishBadge.BESTSELLER;
            }
            menuCrossSellDishBadge2 = menuCrossSellDishBadge;
            if (itemLevelOfferTags == null) {
                str4 = null;
            } else {
                if (z11) {
                    itemLevelOfferTags = null;
                }
                if (itemLevelOfferTags != null) {
                    string = StringsKt.u0(CollectionsKt.b0(kotlin.collections.x.v(new String[]{itemLevelOfferTags.getTitle(), itemLevelOfferTags.getSubTitle()}), " ", null, null, null, 62)).toString();
                    if (StringsKt.T(string)) {
                        string = null;
                    }
                    str4 = string;
                } else {
                    str4 = null;
                }
            }
            if (menuItem3.u()) {
                strH = menuItem3.f();
            } else {
                strH = menuItem3.h();
            }
            str5 = strH;
            strH2 = menuItem3.h();
            if (menuItem3.u()) {
                str6 = strH2;
            } else {
                str6 = null;
            }
            str7 = menuItem3.rating;
            if (str7 == null) {
                pVar = null;
            } else {
                if (StringsKt.T(str7)) {
                    str7 = null;
                }
                if (str7 != null) {
                    ratingsPresentationConfig2 = menuItem3.ratingsPresentationConfig;
                    String strZ2 = StringsKt.Z(str7, ".0");
                    str24 = menuItem3.ratingCountV2;
                    if (str24 != null) {
                        str25 = null;
                    } else {
                        str25 = null;
                    }
                    if (ratingsPresentationConfig2 != null) {
                        colors2 = null;
                    } else {
                        colors2 = null;
                    }
                    if (colors2 == null) {
                        colors2 = EmptyList.f87280a;
                    }
                    List list5 = colors2;
                    if (ratingsPresentationConfig2 != null) {
                        gradientDirection2 = null;
                    } else {
                        gradientDirection2 = null;
                    }
                    if (gradientDirection2 == null) {
                        i8 = -1;
                    } else {
                        i8 = c.f75066a[gradientDirection2.ordinal()];
                    }
                    switch (i8) {
                        case 1:
                            menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.RIGHT_LEFT;
                            break;
                        case 2:
                            menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.TOP_BOTTOM;
                            break;
                        case 3:
                            menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.BOTTOM_TOP;
                            break;
                        case 4:
                            menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.TOP_LEFT_BOTTOM_RIGHT;
                            break;
                        case 5:
                            menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.TOP_RIGHT_BOTTOM_LEFT;
                            break;
                        case 6:
                            menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.BOTTOM_RIGHT_TOP_LEFT;
                            break;
                        case 7:
                            menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.BOTTOM_LEFT_TOP_RIGHT;
                            break;
                        default:
                            menuCrossSellGradientOrientation = MenuCrossSellGradientOrientation.LEFT_RIGHT;
                            break;
                    }
                    MenuCrossSellGradientOrientation menuCrossSellGradientOrientation3 = menuCrossSellGradientOrientation;
                    if (ratingsPresentationConfig2 != null) {
                        ratingIconColor2 = ratingsPresentationConfig2.getRatingIconColor();
                    } else {
                        ratingIconColor2 = null;
                    }
                    TextColor textColorC7 = in.swiggy.android.dlsutils.e.c(ratingIconColor2, "color_positive");
                    if (ratingsPresentationConfig2 != null) {
                        ratingTextColor2 = ratingsPresentationConfig2.getRatingTextColor();
                    } else {
                        ratingTextColor2 = null;
                    }
                    TextColor textColorC8 = in.swiggy.android.dlsutils.e.c(ratingTextColor2, "text_color_high_emphasis");
                    if (ratingsPresentationConfig2 != null) {
                        ratingCountTextColor2 = ratingsPresentationConfig2.getRatingCountTextColor();
                    } else {
                        ratingCountTextColor2 = null;
                    }
                    TextColor textColorC9 = in.swiggy.android.dlsutils.e.c(ratingCountTextColor2, "text_color_high_emphasis");
                    if (ratingsPresentationConfig2 != null) {
                        textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                    } else {
                        textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                    }
                    TextStyleV2 textStyleV6 = textStyleV2L0;
                    if (ratingsPresentationConfig2 != null) {
                        textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                    } else {
                        textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                    }
                    TextStyleV2 textStyleV7 = textStyleV2L1;
                    if (ratingsPresentationConfig2 != null) {
                        z8 = z9;
                    } else {
                        z8 = false;
                    }
                    pVar = new p(strZ2, str25, list5, menuCrossSellGradientOrientation3, textColorC7, textColorC8, textColorC9, textStyleV6, textStyleV7, z8);
                } else {
                    pVar = null;
                }
            }
            str8 = menuItem3.mImagePath;
            if (str8 != null) {
                str9 = null;
            } else {
                str9 = null;
            }
            if (listingMenuItem.getRestaurant().q()) {
                z3 = false;
            } else {
                z3 = false;
            }
            z4 = !listingMenuItem.getRestaurant().q();
            if (sVarA != null) {
                i6 = 136;
            } else {
                i6 = 124;
            }
            iB = this.f75069c.b(menuItem3, listingMenuItem.getRestaurant());
            addButtonConfiguration = listingMenuItem.getAddButtonConfiguration();
            if (addButtonConfiguration != null) {
                text = addButtonConfiguration.getText();
            } else {
                text = null;
            }
            addButtonConfiguration2 = listingMenuItem.getAddButtonConfiguration();
            if (addButtonConfiguration2 != null) {
                icon = addButtonConfiguration2.getIcon();
            } else {
                icon = null;
            }
            aVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.a(text, icon);
            mVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.m(str32, str34, menuCrossSellDietaryType2, menuCrossSellDishBadge2, str4, str5, str6, sVarA, pVar, str9, z3, iB, aVar, z4, i6, null);
            str10 = str32;
            str11 = str6;
            pVar2 = pVar;
            str12 = str9;
            str13 = str34;
            menuCrossSellDishBadge3 = menuCrossSellDishBadge2;
            str14 = str4;
            if (zY) {
                menuItem = listingMenuItem.getMenuItem();
                ratingsPresentationConfig = menuItem.ratingsPresentationConfig;
                strM = menuItem.m();
                if (strM != null) {
                    str15 = null;
                } else {
                    str15 = null;
                }
                if (listingMenuItem.getRestaurant().q()) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                String str36 = menuItem.mName;
                if (str36 != null) {
                }
                if (strB0.length() > 10) {
                    strB0 = w.m(kotlin.text.b0.I(10, strB0), " ", kotlin.text.b0.D(10, strB0));
                }
                if (menuItem.u()) {
                    strI = menuItem.g();
                } else {
                    strI = menuItem.i();
                }
                i7 = c.b[menuCrossSellDietaryType2.ordinal()];
                str16 = strI;
                if (i7 != 1) {
                    gridDishFirstDietaryType = GridDishFirstDietaryType.VEG;
                } else if (i7 != 2) {
                    gridDishFirstDietaryType = GridDishFirstDietaryType.NON_VEG;
                } else if (i7 != 3) {
                    gridDishFirstDietaryType = GridDishFirstDietaryType.EGG;
                } else {
                    if (i7 == 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    gridDishFirstDietaryType = GridDishFirstDietaryType.NONE;
                }
                str17 = menuItem.imageOverlayText;
                if (str17 != null) {
                    str18 = str12;
                    str19 = null;
                } else {
                    str18 = str12;
                    str19 = null;
                }
                str20 = menuItem.rating;
                if (str20 != null) {
                    str21 = str16;
                    str22 = null;
                } else {
                    str21 = str16;
                    str22 = null;
                }
                str23 = menuItem.ratingCountV2;
                if (str23 == null) {
                    gridDishFirstDietaryType2 = gridDishFirstDietaryType;
                    strD = null;
                } else {
                    if (StringsKt.T(str23)) {
                        str23 = null;
                    }
                    if (str23 != null) {
                        strD = w.D("(", str23, ")");
                        gridDishFirstDietaryType2 = gridDishFirstDietaryType;
                    } else {
                        gridDishFirstDietaryType2 = gridDishFirstDietaryType;
                        strD = null;
                    }
                }
                if (ratingsPresentationConfig != null) {
                    colors = null;
                } else {
                    colors = null;
                }
                if (colors == null) {
                    colors = EmptyList.f87280a;
                }
                if (ratingsPresentationConfig != null) {
                    gradientDirection = GradientDrawable.Orientation.TOP_BOTTOM;
                } else {
                    gradientDirection = GradientDrawable.Orientation.TOP_BOTTOM;
                }
                if (ratingsPresentationConfig != null) {
                    ratingIconColor = ratingsPresentationConfig.getRatingIconColor();
                } else {
                    ratingIconColor = null;
                }
                TextColor textColorC10 = in.swiggy.android.dlsutils.e.c(ratingIconColor, "color_positive");
                if (ratingsPresentationConfig != null) {
                    ratingTextColor = ratingsPresentationConfig.getRatingTextColor();
                } else {
                    ratingTextColor = null;
                }
                TextColor textColorC11 = in.swiggy.android.dlsutils.e.c(ratingTextColor, "text_color_high_emphasis");
                if (ratingsPresentationConfig != null) {
                    ratingCountTextColor = ratingsPresentationConfig.getRatingCountTextColor();
                } else {
                    ratingCountTextColor = null;
                }
                TextColor textColorC12 = in.swiggy.android.dlsutils.e.c(ratingCountTextColor, "text_color_high_emphasis");
                TextStyleV2 textStyleV8 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                TextStyleV2 textStyleV9 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                if (ratingsPresentationConfig != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z13 = !z5;
                addButtonConfiguration3 = listingMenuItem.getAddButtonConfiguration();
                if (addButtonConfiguration3 != null) {
                    icon2 = addButtonConfiguration3.getIcon();
                    int i17 = AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT.INSTANCE.f27073a;
                    if (icon2 == null) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                } else {
                    z7 = false;
                }
                linkedHashMap = this.I;
                objA = linkedHashMap.get(str10);
                if (objA == null) {
                    objA = i.a(Integer.valueOf(iB));
                    linkedHashMap.put(str10, objA);
                }
                ((q0) ((c0) objA)).l(null, Integer.valueOf(iB));
                c2 = '\n';
                mVar = new in.swiggy.android.widget.menu.cross.sell.compose.kit.m(str10, str13, menuCrossSellDietaryType2, menuCrossSellDishBadge3, str14, str5, str11, sVarA, pVar2, str18, z3, iB, aVar, z4, i6, new in.swiggy.android.widget.grid.dish.first.compose.kit.m(strB0, str5, str21, str11, gridDishFirstDietaryType2, str18, str19, str22, strD, colors, gradientDirection, textColorC10, textColorC11, textColorC12, textStyleV8, textStyleV9, z6, null, z, z5, z13, z7, str15, (kotlinx.coroutines.flow.p0) objA, 4));
            } else {
                c2 = '\n';
            }
            arrayList.add(mVar);
            aVar2 = aVar2;
            q0Var2 = q0Var2;
            z9 = true;
        }
    }

    public final void F() {
        this.t = null;
        this.u = false;
        this.v = new in.swiggy.android.widget.compose.kit.h(0, 0, null, false, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554431);
        this.w = p0.c();
        this.x = false;
        this.H = null;
        this.s.clear();
        v(false);
    }

    public final void G(e eVar) {
        String str = eVar.b.f69896i;
        LinkedHashMap linkedHashMap = this.r;
        g1 g1Var = (g1) linkedHashMap.get(str);
        if (g1Var != null) {
            g1Var.e(null);
        }
        linkedHashMap.put(str, n.w(this.q, null, null, new MenuCrossSellController$scheduleOutgoingRemoval$1(this, str, eVar, null), 3));
    }

    public final void J(Map map) {
        map.getClass();
        this.w = p0.k(this.w, map);
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar = this.t;
        if (aVar == null) {
            return;
        }
        if (this.x) {
            this.t = in.swiggy.android.tejas.feature.menu.crossSell.model.a.a(aVar, in.swiggy.android.tejas.feature.menu.crossSell.model.c.a(aVar.b(), in.swiggy.android.tejas.feature.menu.crossSell.model.b.a(aVar.b().b(), this.w)));
        }
        g();
    }

    public final in.swiggy.android.analytics.gtm.c M(String str, f fVar) {
        String str2;
        boolean zU;
        RequestContextMetadata contextMetadata;
        Restaurant restaurantI = i();
        String str3 = restaurantI != null ? restaurantI.mId : null;
        int i2 = fVar.f75082c + 1;
        f fVar2 = (f) this.f75079m.getValue();
        String str4 = fVar2 != null ? fVar2.f75081a : null;
        if (str4 == null) {
            str4 = "";
        }
        String strK = androidx.camera.core.impl.utils.executor.i.k("{}", "source_item_id", str4);
        String str5 = this.z;
        String strM = androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(strK, "source_item_section", str5 != null ? str5 : ""), "state", ((Boolean) this.f75074h.getValue()).booleanValue() ? "expanded" : "collapsed");
        List list = this.y;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ListingMenuItem) it.next()).getMenuItem().mId);
        }
        String strM2 = androidx.camera.core.impl.utils.executor.i.m(strM, "shown_item_ids", arrayList.toString());
        o8 o8Var = this.f75069c;
        String string = o8Var.a().toString();
        strM2.getClass();
        string.getClass();
        try {
            JSONObject jSONObject = new JSONObject(strM2);
            jSONObject.put("soft_cart_items", string);
            String string2 = JSONObjectInstrumentation.toString(jSONObject);
            string2.getClass();
            str2 = string2;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("DishUtils", e2);
            str2 = strM2;
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2 = this.t;
        String requestId = (aVar2 == null || (contextMetadata = aVar2.getContextMetadata()) == null) ? null : contextMetadata.getRequestId();
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar3 = this.t;
        String widgetId = aVar3 != null ? aVar3.getWidgetId() : null;
        aVar.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        if (restaurantI != null) {
            ICartServiceProvider iCartServiceProvider = o8Var.b;
            String str6 = restaurantI.mId;
            str6.getClass();
            zU = in.swiggy.android.dish.dishviewmodels.h0.u(restaurantI, CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str6), o8Var.f40084c);
        } else {
            zU = false;
        }
        String strValueOf = String.valueOf(zU);
        strValueOf.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapC);
        linkedHashMap.put("is_extra_offer_unlocked", strValueOf);
        return this.f75068a.s(this.b, str, str3, i2, str2, linkedHashMap);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        n.h(this.q, null);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.f75077k;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        in.swiggy.android.analytics.gtm.c cVarS;
        AnalyticsData analyticsData;
        Integer position;
        AnalyticsData analyticsData2;
        in.swiggy.android.analytics.gtm.c cVarS2;
        String str;
        bVar.getClass();
        ListingMenuItem listingMenuItem = null;
        listingMenuItem = null;
        in.swiggy.android.widget.menu.cross.sell.compose.kit.i iVar = bVar instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.i ? (in.swiggy.android.widget.menu.cross.sell.compose.kit.i) bVar : null;
        if (iVar == null) {
            return;
        }
        boolean zEquals = iVar.equals(in.swiggy.android.widget.menu.cross.sell.compose.kit.h.f75105a);
        in.swiggy.android.analytics.interfaces.a aVar = this.f75068a;
        q0 q0Var = this.f75079m;
        if (zEquals) {
            if (this.F) {
                f fVar = (f) q0Var.getValue();
                if (fVar != null) {
                    aVar.d(M("click-cross-sell-expand-collapse-button", fVar));
                }
                f fVar2 = (f) q0Var.getValue();
                if (fVar2 != null && (str = fVar2.f75081a) != null) {
                    this.s.add(str);
                }
                v(true);
                return;
            }
            q0 q0Var2 = this.f75074h;
            Boolean boolValueOf = Boolean.valueOf(true ^ ((Boolean) q0Var2.getValue()).booleanValue());
            q0Var2.getClass();
            q0Var2.l(null, boolValueOf);
            f fVar3 = (f) q0Var.getValue();
            if (fVar3 == null) {
                return;
            }
            aVar.d(M("click-cross-sell-expand-collapse-button", fVar3));
            return;
        }
        int iW = 0;
        if (iVar instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.e) {
            ListingMenuItem listingMenuItemH = h(((in.swiggy.android.widget.menu.cross.sell.compose.kit.e) iVar).f75102a);
            if (listingMenuItemH != null) {
                in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2 = this.t;
                if (aVar2 != null && y(aVar2) && (cVarS2 = s(listingMenuItemH, "click-item-image", w(listingMenuItemH))) != null) {
                    aVar.d(cVarS2);
                }
                f fVar4 = (f) q0Var.getValue();
                MenuItem menuItem = listingMenuItemH.getMenuItem();
                Restaurant restaurant = listingMenuItemH.getRestaurant();
                AnalyticsData itemAnalyticsData = listingMenuItemH.getItemAnalyticsData();
                if (itemAnalyticsData == null) {
                    analyticsData2 = null;
                } else {
                    in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar3 = this.t;
                    if (aVar3 != null && y(aVar3)) {
                        Restaurant restaurantI = i();
                        if (restaurantI == null) {
                            restaurantI = listingMenuItemH.getRestaurant();
                        }
                        itemAnalyticsData = itemAnalyticsData.copyWithModifiedValue(t(listingMenuItemH, restaurantI));
                    }
                    analyticsData2 = itemAnalyticsData;
                }
                String str2 = fVar4 != null ? fVar4.f75081a : null;
                String str3 = str2 == null ? "" : str2;
                String str4 = fVar4 != null ? fVar4.b : null;
                this.v.p.invoke(new n0(menuItem, restaurant, analyticsData2, (in.swiggy.android.tejas.commons.feature.dishfirst.a) null, new u(str3, str4 == null ? "" : str4, this.z, fVar4 != null ? fVar4.f75082c : 0, 0, !this.F, this.A, 48), 24));
                return;
            }
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.b) {
            ListingMenuItem listingMenuItemH2 = h(((in.swiggy.android.widget.menu.cross.sell.compose.kit.b) iVar).f75099a);
            if (listingMenuItemH2 != null) {
                in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar4 = this.t;
                if (aVar4 != null && (analyticsData = aVar4.getAnalyticsData()) != null && (position = analyticsData.getPosition()) != null) {
                    iW = position.intValue();
                }
                in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar5 = this.t;
                if (aVar5 != null && y(aVar5)) {
                    iW = w(listingMenuItemH2);
                }
                in.swiggy.android.analytics.gtm.c cVarS3 = s(listingMenuItemH2, "click-item-add", iW);
                if (cVarS3 != null) {
                    aVar.d(cVarS3);
                }
                z(listingMenuItemH2, DishCartMutation.ADD, true);
                return;
            }
            return;
        }
        boolean z = iVar instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.g;
        o8 o8Var = this.f75069c;
        if (z) {
            ListingMenuItem listingMenuItemH3 = h(((in.swiggy.android.widget.menu.cross.sell.compose.kit.g) iVar).f75104a);
            if (listingMenuItemH3 != null) {
                int iB = o8Var.b(listingMenuItemH3.getMenuItem(), listingMenuItemH3.getRestaurant()) + 1;
                in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar6 = this.t;
                if (aVar6 != null && y(aVar6)) {
                    iB = w(listingMenuItemH3);
                }
                in.swiggy.android.analytics.gtm.c cVarS4 = s(listingMenuItemH3, "click-item-increment", iB);
                if (cVarS4 != null) {
                    aVar.d(cVarS4);
                }
                z(listingMenuItemH3, DishCartMutation.INCREMENT, true);
                return;
            }
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.d) {
            ListingMenuItem listingMenuItemH4 = h(((in.swiggy.android.widget.menu.cross.sell.compose.kit.d) iVar).f75101a);
            if (listingMenuItemH4 != null) {
                int iB2 = o8Var.b(listingMenuItemH4.getMenuItem(), listingMenuItemH4.getRestaurant()) - 1;
                in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar7 = this.t;
                if (aVar7 != null && y(aVar7)) {
                    iB2 = w(listingMenuItemH4);
                }
                in.swiggy.android.analytics.gtm.c cVarS5 = s(listingMenuItemH4, "click-item-decrement", iB2);
                if (cVarS5 != null) {
                    aVar.d(cVarS5);
                }
                z(listingMenuItemH4, DishCartMutation.DECREMENT, false);
                return;
            }
            return;
        }
        if (iVar.equals(in.swiggy.android.widget.menu.cross.sell.compose.kit.c.f75100a)) {
            this.f75072f.f69854a.a(new h1("web_cart", null, p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility")), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT));
            return;
        }
        if (!(iVar instanceof in.swiggy.android.widget.menu.cross.sell.compose.kit.f)) {
            androidx.work.impl.model.p.j();
            return;
        }
        ListingMenuItem listingMenuItemH5 = h(((in.swiggy.android.widget.menu.cross.sell.compose.kit.f) iVar).f75103a);
        if (listingMenuItemH5 != null) {
            in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar8 = this.t;
            if (aVar8 != null && y(aVar8)) {
                listingMenuItem = listingMenuItemH5;
            }
            if (listingMenuItem == null || (cVarS = s(listingMenuItem, "impression-favorite-dish-item", w(listingMenuItem))) == null) {
                return;
            }
            aVar.a(cVarS);
        }
    }

    public final void g() {
        o8 o8Var;
        String str;
        MenuItem menuItem;
        Restaurant restaurant;
        d dVar = this;
        h hVar = dVar.H;
        if (hVar == null) {
            return;
        }
        String str2 = hVar.f75086a;
        String str3 = hVar.b;
        String str4 = hVar.f75087c;
        int i2 = hVar.f75088d;
        boolean z = hVar.f75089e;
        boolean z2 = hVar.f75090f;
        String str5 = hVar.f75091g;
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar = dVar.t;
        if (aVar == null) {
            return;
        }
        boolean zContains = dVar.s.contains(str2);
        q0 q0Var = dVar.f75079m;
        if (zContains) {
            f fVar = (f) q0Var.getValue();
            if (Intrinsics.e(fVar != null ? fVar.f75081a : null, str2)) {
                dVar.v(true);
            }
        } else {
            in.swiggy.android.tejas.feature.menu.crossSell.model.b bVarB = aVar.b().b();
            Map mapC = bVarB.c();
            if (mapC.isEmpty()) {
                mapC = dVar.w;
            }
            if (dVar.x && mapC.isEmpty()) {
                return;
            }
            ListingMenuItem listingMenuItem = (ListingMenuItem) dVar.w.get(str2);
            Restaurant restaurant2 = listingMenuItem != null ? listingMenuItem.getRestaurant() : null;
            Iterable iterable = (List) bVarB.b().get(str2);
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            ArrayList<ListingMenuItem> arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                ListingMenuItem listingMenuItem2 = (ListingMenuItem) mapC.get((String) it.next());
                if (listingMenuItem2 != null) {
                    arrayList.add(listingMenuItem2);
                }
            }
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            for (ListingMenuItem listingMenuItem3 : arrayList) {
                if (restaurant2 == null || listingMenuItem3.getRestaurant() == restaurant2) {
                    restaurant = restaurant2;
                } else {
                    restaurant = restaurant2;
                    ListingMenuItem listingMenuItemCopy$default = ListingMenuItem.copy$default(listingMenuItem3, null, restaurant, null, null, null, 29, null);
                    listingMenuItemCopy$default.setParentHasTags(listingMenuItem3.getParentHasTags());
                    listingMenuItem3 = listingMenuItemCopy$default;
                }
                arrayList2.add(listingMenuItem3);
                restaurant2 = restaurant;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                o8Var = dVar.f75069c;
                if (!zHasNext) {
                    break;
                }
                Object next = it2.next();
                ListingMenuItem listingMenuItem4 = (ListingMenuItem) next;
                String str6 = str5;
                int i3 = listingMenuItem4.getMenuItem().crossSellFilterClassifier;
                in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2 = aVar;
                if ((i3 & 7) == i3 && o8Var.b(listingMenuItem4.getMenuItem(), listingMenuItem4.getRestaurant()) <= 0) {
                    arrayList3.add(next);
                }
                str5 = str6;
                aVar = aVar2;
            }
            String str7 = str5;
            in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar3 = aVar;
            int iF = aVar3.b().f();
            Integer numValueOf = Integer.valueOf(iF);
            if (iF <= 0) {
                numValueOf = null;
            }
            List listW0 = CollectionsKt.w0(arrayList3, numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE);
            if (listW0.size() < aVar3.b().g()) {
                f fVar2 = (f) q0Var.getValue();
                if (Intrinsics.e(fVar2 != null ? fVar2.f75081a : null, str2)) {
                    dVar.v(true);
                }
            } else {
                f fVar3 = (f) q0Var.getValue();
                e eVarC = fVar3 != null ? dVar.C(fVar3) : null;
                q0 q0Var2 = dVar.o;
                ArrayList arrayListJ0 = CollectionsKt.j0(a0.k(eVarC), ((g) q0Var2.getValue()).f75085c);
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayListJ0.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    Iterator it4 = it3;
                    if (!Intrinsics.e(((e) next2).f75080a.b, str3)) {
                        arrayList4.add(next2);
                    }
                    it3 = it4;
                }
                dVar.p(arrayList4);
                Boolean bool = Boolean.TRUE;
                q0 q0Var3 = dVar.f75074h;
                q0Var3.getClass();
                e eVar = eVarC;
                q0Var3.l(null, bool);
                dVar.y = listW0;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it5 = listW0.iterator();
                while (it5.hasNext()) {
                    String str8 = ((ListingMenuItem) it5.next()).getMenuItem().mId;
                    if (str8 == null) {
                        str8 = "";
                    }
                    linkedHashSet.add(str8);
                }
                dVar.I.keySet().retainAll(linkedHashSet);
                dVar.z = str4;
                if (str7 == null) {
                    ListingMenuItem listingMenuItem5 = (ListingMenuItem) mapC.get(str2);
                    str = (listingMenuItem5 == null || (menuItem = listingMenuItem5.getMenuItem()) == null) ? null : menuItem.mName;
                } else {
                    str = str7;
                }
                dVar.A = str;
                dVar.F = z2;
                dVar.G = null;
                dVar.C++;
                q0Var.l(null, new f(i2, str2, str3, z));
                dVar.f75076j = i.a(dVar.x());
                io.reactivex.disposables.a aVar4 = dVar.J;
                aVar4.e();
                List list = dVar.y;
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj : list) {
                    if (hashSet.add(((ListingMenuItem) obj).getRestaurant().mId)) {
                        arrayList5.add(obj);
                    }
                }
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    Restaurant restaurant3 = ((ListingMenuItem) it6.next()).getRestaurant();
                    MenuCrossSellController$observeActiveItems$2$1 menuCrossSellController$observeActiveItems$2$1 = new MenuCrossSellController$observeActiveItems$2$1(0, dVar, d.class, "publishUi", "publishUi()V", 0);
                    restaurant3.getClass();
                    ICartServiceProvider iCartServiceProvider = o8Var.b;
                    String str9 = restaurant3.mId;
                    str9.getClass();
                    aVar4.b(CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str9).subscribeToCartItemChanged().l(new in.swiggy.android.commonsui.utils.dls.f(new androidx.compose.material.b2(6, menuCrossSellController$observeActiveItems$2$1), 11), new com.squareup.wire.a(new in.swiggy.android.composer.feature.remindNudge.c(27), 10)));
                }
                dVar.D();
                q0 q0Var4 = dVar.f75076j;
                if (q0Var4 == null) {
                    defpackage.e.f("Required value was null.");
                    return;
                }
                e0 e0VarD = i.d(q0Var4);
                MenuCrossSellController$activate$activeSlot$1 menuCrossSellController$activate$activeSlot$1 = new MenuCrossSellController$activate$activeSlot$1(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                dVar = this;
                MenuCrossSellController$activate$activeSlot$2 menuCrossSellController$activate$activeSlot$2 = new MenuCrossSellController$activate$activeSlot$2(0, dVar, d.class, "onImpression", "onImpression()V", 0);
                v vVar = new v(0.5f, null, 5);
                Object value = dVar.f75075i.getValue();
                value.getClass();
                q0Var2.l(null, new g((f) q0Var.getValue(), new h0(e0VarD, menuCrossSellController$activate$activeSlot$1, menuCrossSellController$activate$activeSlot$2, vVar, null, null, false, null, null, null, ((in.swiggy.android.widget.menu.cross.sell.compose.kit.r) value).f75145c, null, null, null, null, null, 64496), arrayList4));
                if (eVar != null) {
                    e eVar2 = eVar;
                    if (!arrayList4.contains(eVar2)) {
                        eVar2 = null;
                    }
                    if (eVar2 != null) {
                        dVar.G(eVar2);
                    }
                }
            }
        }
        dVar.H = null;
    }

    public final ListingMenuItem h(String str) {
        Object next;
        Iterator it = this.y.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.e(((ListingMenuItem) next).getMenuItem().mId, str)) {
                return (ListingMenuItem) next;
            }
        }
        next = null;
        return (ListingMenuItem) next;
    }

    public final Restaurant i() {
        String str;
        ListingMenuItem listingMenuItem;
        Restaurant restaurant;
        f fVar = (f) this.f75079m.getValue();
        if (fVar != null && (str = fVar.f75081a) != null && (listingMenuItem = (ListingMenuItem) this.w.get(str)) != null && (restaurant = listingMenuItem.getRestaurant()) != null) {
            return restaurant;
        }
        ListingMenuItem listingMenuItem2 = (ListingMenuItem) CollectionsKt.firstOrNull(this.y);
        if (listingMenuItem2 != null) {
            return listingMenuItem2.getRestaurant();
        }
        return null;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        f fVar = (f) this.f75079m.getValue();
        if (fVar == null) {
            return;
        }
        String str = fVar.f75081a;
        if (Intrinsics.e(this.G, str)) {
            return;
        }
        this.G = str;
        this.f75068a.a(M("impression-cross-sell", fVar));
    }

    public final void o(in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar, in.swiggy.android.widget.compose.kit.h hVar) {
        in.swiggy.android.tejas.feature.menu.crossSell.model.c cVarB;
        in.swiggy.android.tejas.feature.menu.crossSell.model.b bVarB;
        this.x = aVar.b().b().c().isEmpty();
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2 = this.t;
        Map mapC = (aVar2 == null || (cVarB = aVar2.b()) == null || (bVarB = cVarB.b()) == null) ? null : bVarB.c();
        if (mapC == null) {
            mapC = p0.c();
        }
        if (mapC.isEmpty()) {
            mapC = this.w;
        }
        if (this.x && !mapC.isEmpty()) {
            aVar = in.swiggy.android.tejas.feature.menu.crossSell.model.a.a(aVar, in.swiggy.android.tejas.feature.menu.crossSell.model.c.a(aVar.b(), in.swiggy.android.tejas.feature.menu.crossSell.model.b.a(aVar.b().b(), mapC)));
        }
        this.t = aVar;
        this.v = hVar;
        g();
    }

    public final void p(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((e) it.next()).b.f69896i);
        }
        LinkedHashMap linkedHashMap = this.r;
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (!linkedHashSet.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            g1 g1Var = (g1) linkedHashMap.remove((String) it2.next());
            if (g1Var != null) {
                g1Var.e(null);
            }
        }
    }

    public final in.swiggy.android.analytics.gtm.c s(ListingMenuItem listingMenuItem, String str, int i2) {
        String screenName;
        String context;
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar;
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        q0 q0Var = this.f75079m;
        LinkedHashMap linkedHashMap = null;
        if (((f) q0Var.getValue()) == null) {
            return null;
        }
        Restaurant restaurantI = i();
        if (restaurantI == null) {
            restaurantI = listingMenuItem.getRestaurant();
        }
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2 = this.t;
        if (aVar2 == null || (analyticsData2 = aVar2.getAnalyticsData()) == null || (screenName = analyticsData2.getScreenName()) == null) {
            screenName = this.b;
        }
        String str2 = screenName;
        String strT = t(listingMenuItem, restaurantI);
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar3 = this.t;
        if (aVar3 == null || (analyticsData = aVar3.getAnalyticsData()) == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        String strK = androidx.camera.core.impl.utils.executor.i.k(context, "adFlag", String.valueOf(restaurantI.isPromoted));
        String str3 = listingMenuItem.getMenuItem().mImagePath;
        boolean z = false;
        boolean z2 = str3 == null || str3.length() == 0;
        strK.getClass();
        String strK2 = androidx.camera.core.impl.utils.executor.i.k(strK, "imageFlag", String.valueOf(!z2));
        strK2.getClass();
        String strO = androidx.camera.core.impl.utils.executor.i.o(androidx.camera.core.impl.utils.executor.i.k(strK2, "Source", "direct"), String.valueOf(this.y.indexOf(listingMenuItem) + 1));
        f fVar = (f) q0Var.getValue();
        String str4 = fVar != null ? fVar.f75081a : null;
        if (str4 == null) {
            str4 = "";
        }
        String strM = androidx.camera.core.impl.utils.executor.i.m(strO, "source_item_id", str4);
        String str5 = this.z;
        String strM2 = androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(strM, "source_item_section", str5 != null ? str5 : ""), "section", (this.F && (aVar = this.t) != null && y(aVar)) ? "99 cross sell" : "cross sell"), "soft_cart_items", this.f75069c.a().toString());
        String str6 = restaurantI.mId;
        str6.getClass();
        String strM3 = androidx.camera.core.impl.utils.executor.i.m(strM2, "restaurantid", str6);
        String str7 = listingMenuItem.getMenuItem().mId;
        str7.getClass();
        String strM4 = androidx.camera.core.impl.utils.executor.i.m(strM3, "item_id", str7);
        Map mapQ = androidx.compose.ui.unit.a.q("category", x0.l("PH", String.valueOf(in.swiggy.android.dish.dishviewmodels.h0.T(restaurantI) || restaurantI.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a()));
        String strK3 = listingMenuItem.getMenuItem().k();
        strK3.getClass();
        s sVarA = this.f75071e.a(listingMenuItem);
        if (sVarA != null && sVarA.f75155c) {
            z = true;
        }
        String strValueOf = String.valueOf(z);
        strValueOf.getClass();
        if (mapQ != null) {
            linkedHashMap = new LinkedHashMap(mapQ);
            linkedHashMap.put("extra_offer_price", strK3);
            linkedHashMap.put("is_extra_offer_unlocked", strValueOf);
        }
        return this.f75068a.s(str2, str, strT, i2, strM4, linkedHashMap);
    }

    public final String t(ListingMenuItem listingMenuItem, Restaurant restaurant) {
        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar = this.t;
        if (aVar != null && y(aVar)) {
            return w.m(restaurant.mId, "~", listingMenuItem.getMenuItem().mId);
        }
        String str = listingMenuItem.getMenuItem().mId;
        str.getClass();
        return str;
    }

    public final void v(boolean z) {
        f fVar;
        q0 q0Var = this.f75079m;
        e eVarC = (!z || (fVar = (f) q0Var.getValue()) == null) ? null : C(fVar);
        this.J.e();
        List listJ0 = EmptyList.f87280a;
        this.y = listJ0;
        this.I.clear();
        this.z = null;
        this.A = null;
        this.F = false;
        this.D = null;
        this.G = null;
        q0Var.k(null);
        in.swiggy.android.widget.menu.cross.sell.compose.kit.r rVarX = x();
        q0 q0Var2 = this.f75075i;
        q0Var2.getClass();
        q0Var2.l(null, rVarX);
        this.f75076j = null;
        q0 q0Var3 = this.o;
        if (z) {
            listJ0 = CollectionsKt.j0(a0.k(eVarC), ((g) q0Var3.getValue()).f75085c);
        }
        p(listJ0);
        g gVar = new g(listJ0, 3);
        q0Var3.getClass();
        q0Var3.l(null, gVar);
        if (eVarC != null) {
            G(eVarC);
        }
    }

    public final int w(ListingMenuItem listingMenuItem) {
        Iterator it = this.y.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (Intrinsics.e(((ListingMenuItem) it.next()).getMenuItem().mId, listingMenuItem.getMenuItem().mId)) {
                return i2 + 1;
            }
            i2++;
        }
        i2 = -1;
        return i2 + 1;
    }

    public final in.swiggy.android.widget.menu.cross.sell.compose.kit.r x() {
        return new in.swiggy.android.widget.menu.cross.sell.compose.kit.r("menu_cross_sell_hidden", new in.swiggy.android.widget.menu.cross.sell.compose.kit.n(MenuCrossSellHeaderVersion.V1, new in.swiggy.android.widget.menu.cross.sell.compose.kit.q(TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, ""), null, "", 0, null, k.f75107a, MenuCrossSellPointerSide.LEFT, null, true, false), new in.swiggy.android.widget.menu.cross.sell.compose.kit.o(MenuCrossSellVariant.ONE, 1, 124, 132, false), EmptyList.f87280a, i.d(this.f75074h));
    }

    public final boolean y(in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar) {
        if (aVar.getWidgetType() == WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT) {
            String value = ((IFeatureFlags) this.f75073g.b).getValue("menu_cross_sell_compact_item_kill_switch");
            if (value == null) {
                value = "true";
            }
            if (com.facebook.appevents.j.O(value, false)) {
                return true;
            }
        }
        return false;
    }

    public final void z(ListingMenuItem listingMenuItem, DishCartMutation dishCartMutation, boolean z) {
        this.v.p.invoke(new in.swiggy.android.widget.dish.compose.kit.b(new in.swiggy.android.widget.dish.compose.kit.c(listingMenuItem.getMenuItem(), listingMenuItem.getRestaurant(), dishCartMutation, new androidx.compose.foundation.contextmenu.j(z, listingMenuItem, 15), new in.swiggy.android.widget.faq.compose.a(listingMenuItem, 22))));
    }
}
