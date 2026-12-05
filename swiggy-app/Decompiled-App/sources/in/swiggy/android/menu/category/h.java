package in.swiggy.android.menu.category;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.n;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.menu.header.model.CreativeType;
import in.swiggy.android.tejas.feature.menu.header.model.HeaderDescriptionSuffix;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.text.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ kotlin.reflect.k[] p0;
    public final ObservableField A;
    public final String B;
    public final HeaderDescriptionSuffix C;
    public final ObservableField D;
    public final Lazy E;
    public final ObservableField F;
    public final ObservableBoolean G;
    public final ObservableBoolean H;
    public final ObservableBoolean I;
    public final ObservableBoolean J;
    public final ObservableField K;
    public ObservableField L;
    public final ObservableField M;
    public final Lazy N;
    public final ObservableField O;
    public final ObservableField P;
    public final ObservableField Q;
    public final ObservableField R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public boolean W;
    public final Lazy X;
    public in.swiggy.android.listingkit.handlers.a Y;
    public final in.swiggy.android.dls.compose.filterchip.c Z;
    public final e c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.header.model.c f55689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ListingCardEntity f55690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f55691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f55692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f55693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f55694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AnalyticsData f55695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CategoryStyle f55696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SeparatorStyle f55697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f55698m;
    public in.swiggy.android.mvvm.services.k n;
    public in.swiggy.android.repositories.interfaces.b o;
    public in.swiggy.android.commons.utils.contextservice.c p;
    public dagger.a q;
    public in.swiggy.android.analytics.interfaces.a r;
    public h1 s;
    public final g t;
    public String u;
    public final ObservableField v;
    public final ObservableField w;
    public final CreativeType x;
    public final List y;
    public final Lazy z;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(h.class, "itemsCount", "getItemsCount()I", 0);
        q.f87457a.getClass();
        p0 = new kotlin.reflect.k[]{mutablePropertyReference1Impl};
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    public h(in.swiggy.android.tejas.feature.menu.header.model.c cVar, ListingCardEntity listingCardEntity, boolean z, boolean z2, AnalyticsData analyticsData, CategoryStyle categoryStyle, SeparatorStyle separatorStyle, int i2) {
        int iB;
        String strValueOf;
        listingCardEntity = (i2 & 2) != 0 ? null : listingCardEntity;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        z = (i2 & 8) != 0 ? false : z;
        z2 = (i2 & 16) != 0 ? false : z2;
        int i4 = 1;
        boolean z3 = (i2 & 32) != 0;
        analyticsData = (i2 & 64) != 0 ? null : analyticsData;
        categoryStyle = (i2 & 128) != 0 ? null : categoryStyle;
        separatorStyle = (i2 & 256) != 0 ? null : separatorStyle;
        cVar.getClass();
        this.f55689d = cVar;
        this.f55690e = listingCardEntity;
        this.f55691f = arrayList;
        this.f55692g = z;
        this.f55693h = z2;
        this.f55694i = z3;
        this.f55695j = analyticsData;
        this.f55696k = categoryStyle;
        this.f55697l = separatorStyle;
        int i5 = 2;
        this.f55698m = 2;
        if (listingCardEntity == null || !(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d)) {
            iB = cVar.b();
        } else {
            in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity;
            if (dVar.c().h().isEmpty()) {
                iB = cVar.b();
            } else {
                iB = dVar.c().h().size();
            }
        }
        this.t = new g(Integer.valueOf(iB), this, i3);
        if (S3() <= 0 || !z3) {
            strValueOf = String.valueOf(cVar.j());
        } else {
            strValueOf = cVar.j() + " (" + S3() + ")";
        }
        this.u = strValueOf;
        this.v = new ObservableField("");
        this.w = new ObservableField(new LinkedHashMap());
        in.swiggy.android.tejas.feature.menu.header.model.b bVarK = cVar.k();
        this.x = bVarK != null ? bVarK.b() : null;
        in.swiggy.android.tejas.feature.menu.header.model.b bVarK2 = cVar.k();
        this.y = bVarK2 != null ? bVarK2.c() : null;
        this.z = LazyKt.lazy(new e(this, i3));
        this.A = new ObservableField("");
        this.B = cVar.f();
        this.C = cVar.i();
        this.D = new ObservableField();
        this.E = LazyKt.lazy(new e(this, i4));
        this.F = new ObservableField(Boolean.FALSE);
        this.G = new ObservableBoolean(false);
        this.H = new ObservableBoolean(this.f55692g);
        this.I = new ObservableBoolean(true);
        this.J = new ObservableBoolean(false);
        this.K = new ObservableField("");
        this.L = new ObservableField("");
        this.M = new ObservableField("");
        this.N = LazyKt.lazy(new e(this, i5));
        this.O = new ObservableField(0);
        this.P = new ObservableField(0);
        this.Q = new ObservableField(0);
        this.R = new ObservableField(0);
        this.S = LazyKt.lazy(new e(this, 3));
        this.T = LazyKt.lazy(new e(this, 4));
        this.U = LazyKt.lazy(new e(this, 5));
        this.V = LazyKt.lazy(new e(this, 6));
        this.X = LazyKt.lazy(new e(this, 7));
        this.Z = new in.swiggy.android.dls.compose.filterchip.c(this, 27);
        this.c0 = new e(this, 8);
    }

    public final in.swiggy.android.commons.utils.contextservice.c R3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.p;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final int S3() {
        kotlin.reflect.k kVar = p0[0];
        g gVar = this.t;
        gVar.getClass();
        kVar.getClass();
        return ((Number) ((Comparable) gVar.b)).intValue();
    }

    public final in.swiggy.android.mvvm.services.k T3() {
        in.swiggy.android.mvvm.services.k kVar = this.n;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final int U3(Dimension dimension) {
        DimensionType type = dimension != null ? dimension.getType() : null;
        int i2 = type == null ? -1 : f.f55686a[type.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? T3().n(in.swiggy.android.commonsui.ui.g.dimen_32dp) : (int) (dimension.getValue() * Resources.getSystem().getDisplayMetrics().density);
        }
        return (int) (dimension.getValue() * Resources.getSystem().getDisplayMetrics().heightPixels);
    }

    public final String V3(int i2, boolean z) {
        CategoryStyle categoryStyle = this.f55696k;
        WidgetType widgetType = categoryStyle != null ? categoryStyle.getWidgetType() : null;
        WidgetType widgetType2 = WidgetType.WIDGET_TYPE_DISH_FIRST_REVAMPED_V2;
        in.swiggy.android.tejas.feature.menu.header.model.c cVar = this.f55689d;
        if (widgetType == widgetType2) {
            in.swiggy.android.mvvm.services.k kVarT3 = T3();
            int i3 = in.swiggy.android.menu.g.menu_category_title;
            String strJ = cVar.j();
            if (strJ == null) {
                strJ = "";
            }
            return kVarT3.g(new Object[]{strJ, Integer.valueOf(i2)}, i3, i2);
        }
        if (i2 <= 0 || !z) {
            return String.valueOf(cVar.j());
        }
        return cVar.j() + " (" + i2 + ")";
    }

    public final boolean W3() {
        HeaderDescriptionSuffix headerDescriptionSuffix = this.C;
        String displayText = headerDescriptionSuffix != null ? headerDescriptionSuffix.getDisplayText() : null;
        Boolean boolValueOf = Boolean.valueOf(displayText == null || displayText.length() == 0);
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.e(boolValueOf, bool)) {
            List offerIds = headerDescriptionSuffix != null ? headerDescriptionSuffix.getOfferIds() : null;
            if (!Intrinsics.e(Boolean.valueOf(offerIds == null || offerIds.isEmpty()), bool)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() throws Throwable {
        LabelFont titleTypography;
        Throwable th;
        SpannableString spannableString;
        String str;
        Lazy lazy = this.X;
        boolean zBooleanValue = ((Boolean) lazy.getF87262a()).booleanValue();
        Lazy lazy2 = this.T;
        in.swiggy.android.tejas.feature.menu.header.model.c cVar = this.f55689d;
        Lazy lazy3 = this.S;
        if (zBooleanValue) {
            in.swiggy.android.widget.commons.i iVar = (in.swiggy.android.widget.commons.i) lazy3.getF87262a();
            iVar.f69584e.f(com.google.android.play.core.appupdate.b.Q(8.0f, ((in.swiggy.android.commons.utils.contextservice.b) iVar.b).f31949a));
            ((in.swiggy.android.widget.commons.b) lazy2.getF87262a()).f69518f.f(LabelFont.DlsHeader5Black);
        } else {
            in.swiggy.android.widget.commons.i iVar2 = (in.swiggy.android.widget.commons.i) lazy3.getF87262a();
            SeparatorStyle separatorStyle = this.f55697l;
            iVar2.f69584e.f(com.google.android.play.core.appupdate.b.Q(separatorStyle != null ? separatorStyle.getHeight() : 16.0f, ((in.swiggy.android.commons.utils.contextservice.b) iVar2.b).f31949a));
            ObservableField observableField = ((in.swiggy.android.widget.commons.b) lazy2.getF87262a()).f69518f;
            HeaderStyling headerStylingC = cVar.c();
            if (headerStylingC == null || (titleTypography = headerStylingC.getTitleTypography()) == null) {
                titleTypography = LabelFont.DlsSubHeader1Bold;
            }
            observableField.f(titleTypography);
        }
        String str2 = this.B;
        boolean z = true;
        Boolean boolValueOf = Boolean.valueOf(!(str2 == null || str2.length() == 0) || W3());
        ObservableField observableField2 = this.F;
        observableField2.f(boolValueOf);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString2 = new SpannableString(str2);
        HeaderDescriptionSuffix headerDescriptionSuffix = this.C;
        if (headerDescriptionSuffix == null || headerDescriptionSuffix.getDisplayText() == null || headerDescriptionSuffix.getOfferIds() == null) {
            th = null;
            spannableString = null;
        } else {
            spannableString = new SpannableString(headerDescriptionSuffix.getDisplayText());
            UnderlineSpan underlineSpan = new UnderlineSpan();
            StyleSpan styleSpan = new StyleSpan(1);
            th = null;
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(T3().a(in.swiggy.android.dls.g.slateAlpha75));
            String displayText = headerDescriptionSuffix.getDisplayText();
            int length = displayText != null ? displayText.length() : 0;
            spannableString.setSpan(underlineSpan, 0, length, 17);
            spannableString.setSpan(styleSpan, 0, length, 17);
            spannableString.setSpan(foregroundColorSpan, 0, length, 17);
        }
        spannableStringBuilder.append((CharSequence) spannableString2);
        if (spannableString != null) {
            if (com.facebook.appevents.j.C(str2 != null ? Boolean.valueOf(x.p(str2, " ", false)) : th)) {
                spannableStringBuilder.append((CharSequence) new SpannableString(" "));
            }
            spannableStringBuilder.append((CharSequence) spannableString);
        }
        this.D.f(spannableStringBuilder);
        this.G.f(false);
        this.I.f((this.f55690e instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) && !((Boolean) lazy.getF87262a()).booleanValue());
        int iB = cVar.b();
        ObservableField observableField3 = this.K;
        if (iB <= 0 || this.n == null) {
            observableField3.f(cVar.j());
        } else {
            observableField3.f(T3().d(in.swiggy.android.menu.h.menu_category_header_content_description, cVar.j(), Integer.valueOf(S3())));
        }
        final n[] nVarArr = {this.H};
        this.L = new ObservableField<String>(nVarArr) { // from class: in.swiggy.android.menu.category.MenuCategoryHeaderViewModel$setActionContentDescription$1
            @Override // androidx.databinding.ObservableField
            public final Object e() {
                h hVar = this.f55661c;
                return hVar.H.b ? hVar.T3().getString(in.swiggy.android.menu.h.action_menu_category_minimize_content_description) : hVar.T3().getString(in.swiggy.android.menu.h.action_menu_category_expand_content_description);
            }
        };
        if (!this.W) {
            AnalyticsData analyticsData = this.f55695j;
            if (analyticsData != null) {
                String strJ = cVar.j();
                if (strJ == null) {
                    strJ = "-";
                }
                try {
                    JSONObject jSONObject = new JSONObject("{}");
                    jSONObject.put("section", strJ);
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    str = string;
                } catch (JSONException e2) {
                    w.l("DishUtils", e2);
                    str = "{}";
                }
                in.swiggy.android.analytics.interfaces.a aVar = this.r;
                if (aVar == null) {
                    Intrinsics.l("eventHandler");
                    throw th;
                }
                String screenName = analyticsData.getScreenName();
                String clickObjectName = analyticsData.getClickObjectName();
                if (clickObjectName == null) {
                    clickObjectName = "impression-widget";
                }
                String str3 = clickObjectName;
                String value = analyticsData.getValue();
                String str4 = value == null ? "-" : value;
                Integer position = analyticsData.getPosition();
                in.swiggy.android.analytics.gtm.c cVarF = aVar.f(position != null ? position.intValue() : 9999, screenName, str3, str4, str);
                in.swiggy.android.analytics.interfaces.a aVar2 = this.r;
                if (aVar2 == null) {
                    Intrinsics.l("eventHandler");
                    throw th;
                }
                aVar2.a(cVarF);
            }
            this.W = true;
        }
        this.u = V3(S3(), this.f55694i);
        in.swiggy.android.tejas.feature.menu.header.model.b bVarK = cVar.k();
        String strA = bVarK != null ? bVarK.a() : th;
        in.swiggy.android.tejas.feature.menu.header.model.b bVarK2 = cVar.k();
        FavouriteItemStyle favouriteItemStyleD = bVarK2 != null ? bVarK2.d() : th;
        ObservableField observableField4 = this.v;
        if (strA == 0 || strA.length() == 0 || favouriteItemStyleD == 0) {
            observableField4.f("");
        } else {
            if (this.x == CreativeType.CREATIVE_TYPE_LOTTIE) {
                observableField4.f(in.swiggy.android.commons.utils.contextservice.c.l(R3(), U3(favouriteItemStyleD.getHeight()), U3(favouriteItemStyleD.getWidth()), strA, null, 56));
                List<DynamicInfoV2> list = this.y;
                if (list != null) {
                    for (DynamicInfoV2 dynamicInfoV2 : list) {
                        if (dynamicInfoV2 != null && (dynamicInfoV2.getDynamicValue() instanceof DynamicValue.Value)) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            String key = dynamicInfoV2.getKey();
                            DynamicValue dynamicValue = dynamicInfoV2.getDynamicValue();
                            dynamicValue.getClass();
                            linkedHashMap.put(key, ((DynamicValue.Value) dynamicValue).getValue());
                            this.w.f(linkedHashMap);
                        }
                    }
                }
            } else {
                observableField4.f(in.swiggy.android.commons.utils.contextservice.c.l(R3(), U3(favouriteItemStyleD.getHeight()), U3(favouriteItemStyleD.getWidth()), strA, null, 56));
            }
            this.O.f(Integer.valueOf(U3(favouriteItemStyleD.getHeight())));
            this.P.f(Integer.valueOf(U3(favouriteItemStyleD.getWidth())));
        }
        in.swiggy.android.tejas.feature.menu.header.model.b bVarH = cVar.h();
        String strA2 = bVarH != null ? bVarH.a() : th;
        in.swiggy.android.tejas.feature.menu.header.model.b bVarH2 = cVar.h();
        FavouriteItemStyle favouriteItemStyleD2 = th;
        if (bVarH2 != null) {
            favouriteItemStyleD2 = bVarH2.d();
        }
        ObservableField observableField5 = this.A;
        if (strA2 != 0 && strA2.length() != 0 && favouriteItemStyleD2 != 0) {
            observableField2.f(Boolean.FALSE);
            observableField5.f(in.swiggy.android.commons.utils.contextservice.c.l(R3(), U3(favouriteItemStyleD2.getHeight()), U3(favouriteItemStyleD2.getWidth()), strA2, null, 56));
            this.Q.f(Integer.valueOf(U3(favouriteItemStyleD2.getHeight())));
            this.R.f(Integer.valueOf(U3(favouriteItemStyleD2.getWidth())));
            return;
        }
        observableField5.f("");
        if ((str2 == null || str2.length() == 0) && !W3()) {
            z = false;
        }
        observableField2.f(Boolean.valueOf(z));
    }
}
