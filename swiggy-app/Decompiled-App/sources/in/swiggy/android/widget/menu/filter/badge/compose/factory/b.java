package in.swiggy.android.widget.menu.filter.badge.compose.factory;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import androidx.work.impl.model.p;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.instamart_tooltip_kit.a1;
import in.swiggy.android.instamart_tooltip_kit.o1;
import in.swiggy.android.instamart_tooltip_kit.u;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterType;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.MenuFilterChipKind;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.f;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.j;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.k;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.l;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.r;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.s;
import in.swiggy.android.widget.menu.filter.badge.compose.kit.t;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.z;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.filter.model.b f75215a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f75218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f75219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f75220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f75221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f75222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f75223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b2 f75225l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SharedPreferences f75226m;
    public final IFeatureFlags n;
    public final a1 o;
    public final Map p;
    public boolean q;
    public boolean r;
    public final q0 s;
    public final e0 t;
    public final q u;

    /* JADX WARN: Code duplicated, block: B:109:0x0263  */
    /* JADX WARN: Code duplicated, block: B:117:0x0282  */
    /* JADX WARN: Code duplicated, block: B:120:0x0287  */
    /* JADX WARN: Code duplicated, block: B:123:0x0293  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a4 A[LOOP:4: B:121:0x028d->B:126:0x02a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:144:0x02dd A[LOOP:3: B:107:0x025d->B:144:0x02dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:153:0x0318  */
    /* JADX WARN: Code duplicated, block: B:156:0x0327  */
    /* JADX WARN: Code duplicated, block: B:159:0x032e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0332  */
    /* JADX WARN: Code duplicated, block: B:162:0x0339  */
    /* JADX WARN: Code duplicated, block: B:164:0x033d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0343  */
    /* JADX WARN: Code duplicated, block: B:167:0x034e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0351  */
    /* JADX WARN: Code duplicated, block: B:181:0x0386  */
    /* JADX WARN: Code duplicated, block: B:183:0x0389  */
    /* JADX WARN: Code duplicated, block: B:185:0x0394  */
    /* JADX WARN: Code duplicated, block: B:191:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:204:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x02e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x02e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x02a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00df  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:41:0x0100  */
    /* JADX WARN: Code duplicated, block: B:43:0x0106  */
    /* JADX WARN: Code duplicated, block: B:44:0x0109  */
    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114  */
    /* JADX WARN: Code duplicated, block: B:52:0x011b  */
    /* JADX WARN: Code duplicated, block: B:54:0x011e  */
    /* JADX WARN: Code duplicated, block: B:58:0x012d  */
    /* JADX WARN: Code duplicated, block: B:59:0x012f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0132  */
    /* JADX WARN: Code duplicated, block: B:61:0x0135  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [kotlin.Triple] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [in.swiggy.android.widget.menu.filter.badge.compose.kit.t] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r34v0, types: [in.swiggy.android.widget.faq.compose.a] */
    /* JADX WARN: Type inference failed for: r3v19, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r5v26, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object, java.lang.String] */
    public b(in.swiggy.android.tejas.feature.menu.filter.model.b bVar, h hVar, String str, String str2, boolean z, String str3, boolean z2, boolean z3, String str4, String str5, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.widget.faq.compose.a aVar2) throws Throwable {
        Map<String, String> mapC;
        Throwable th;
        ?? r27;
        ArrayList arrayList;
        Iterator it;
        ?? triple;
        String str6;
        int iIntValue;
        in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVar;
        String tooltipFrequency;
        int iIntValue2;
        String imageId;
        ?? r6;
        Object obj;
        boolean z4;
        String title;
        boolean z5;
        t sVar;
        in.swiggy.android.tejas.feature.menu.vegfilter.model.a ftueBehaviour;
        boolean zE;
        Integer intOrNull;
        in.swiggy.android.tejas.feature.menu.vegfilter.model.d tooltip;
        String filterId;
        ?? r5;
        Iterator it2;
        int i2;
        String title2;
        String imageId2;
        l lVar;
        MenuFilterType filterType;
        MenuFilterType menuFilterType;
        MenuFilterChipKind menuFilterChipKind;
        String title3;
        a1 a1Var = new a1();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        aVar.getClass();
        b2Var.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        this.f75215a = bVar;
        this.b = hVar;
        this.f75216c = str;
        this.f75217d = str2;
        this.f75218e = z;
        this.f75219f = str3;
        this.f75220g = z2;
        this.f75221h = z3;
        this.f75222i = str4;
        this.f75223j = str5;
        this.f75224k = aVar;
        this.f75225l = b2Var;
        this.f75226m = sharedPreferences;
        this.n = iFeatureFlags;
        this.o = a1Var;
        AnalyticsData analyticsData = bVar.getAnalyticsData();
        Throwable th2 = null;
        if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = bVar.getContextMetadata();
            String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            String widgetId = bVar.getWidgetId();
            aVar3.getClass();
            mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        }
        this.p = mapC;
        List<in.swiggy.android.tejas.feature.menu.vegfilter.model.c> listB = bVar.a().b();
        ArrayList arrayList2 = new ArrayList();
        for (in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar : listB) {
            String filterId2 = cVar.getFilterId();
            if (filterId2 == null) {
                if (cVar.getFilterType().isPureVegDisplay()) {
                    filterId2 = "PURE_VEG_DISPLAY";
                    if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_VEG_TOGGLE) {
                        menuFilterChipKind = MenuFilterChipKind.VEG;
                    } else if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_NON_VEG_TOGGLE) {
                        menuFilterChipKind = MenuFilterChipKind.NON_VEG;
                    } else if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_PURE_VEG_DISPLAY) {
                        menuFilterChipKind = MenuFilterChipKind.PURE_VEG;
                    } else if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED) {
                        menuFilterChipKind = MenuFilterChipKind.IMAGE_VIEW;
                    } else {
                        filterType = cVar.getFilterType();
                        menuFilterType = MenuFilterType.FILTER_TYPE_NORMAL;
                        if (filterType != menuFilterType && filterId2.equalsIgnoreCase("EATRIGHT")) {
                            menuFilterChipKind = MenuFilterChipKind.EAT_RIGHT;
                        } else if (cVar.getFilterType() == menuFilterType) {
                            menuFilterChipKind = MenuFilterChipKind.INLINE;
                        } else {
                            menuFilterChipKind = null;
                        }
                    }
                    if (menuFilterChipKind != null) {
                        title3 = cVar.getTitle();
                        if (title3 == null) {
                            switch (a.f75214a[menuFilterChipKind.ordinal()]) {
                                case 1:
                                    title3 = "Veg";
                                    break;
                                case 2:
                                    title3 = "Non Veg";
                                    break;
                                case 3:
                                    title3 = "Pure Veg";
                                    break;
                                case 4:
                                    title3 = "EatRight";
                                    break;
                                case 5:
                                case 6:
                                    title3 = filterId2;
                                    break;
                                default:
                                    p.j();
                                    throw null;
                            }
                        } else {
                            title3 = StringsKt.T(title3) ? null : title3;
                            if (title3 == null) {
                                switch (a.f75214a[menuFilterChipKind.ordinal()]) {
                                    case 1:
                                        title3 = "Veg";
                                        break;
                                    case 2:
                                        title3 = "Non Veg";
                                        break;
                                    case 3:
                                        title3 = "Pure Veg";
                                        break;
                                    case 4:
                                        title3 = "EatRight";
                                        break;
                                    case 5:
                                    case 6:
                                        title3 = filterId2;
                                        break;
                                    default:
                                        p.j();
                                        throw null;
                                }
                            }
                        }
                        lVar = new l(filterId2, title3, cVar.getDescription(), cVar.getIsSelected(), cVar.getDisplayImage(), cVar.getUnselectedDisplayImage(), menuFilterChipKind);
                    }
                }
                if (lVar != null) {
                    arrayList2.add(lVar);
                }
            } else {
                filterId2 = StringsKt.T(filterId2) ? null : filterId2;
                if (filterId2 != null) {
                    if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_VEG_TOGGLE) {
                        menuFilterChipKind = MenuFilterChipKind.VEG;
                    } else if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_NON_VEG_TOGGLE) {
                        menuFilterChipKind = MenuFilterChipKind.NON_VEG;
                    } else if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_PURE_VEG_DISPLAY) {
                        menuFilterChipKind = MenuFilterChipKind.PURE_VEG;
                    } else if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED) {
                        menuFilterChipKind = MenuFilterChipKind.IMAGE_VIEW;
                    } else {
                        filterType = cVar.getFilterType();
                        menuFilterType = MenuFilterType.FILTER_TYPE_NORMAL;
                        if (filterType != menuFilterType) {
                            if (cVar.getFilterType() == menuFilterType) {
                                menuFilterChipKind = MenuFilterChipKind.INLINE;
                            } else {
                                menuFilterChipKind = null;
                            }
                        } else if (cVar.getFilterType() == menuFilterType) {
                            menuFilterChipKind = MenuFilterChipKind.INLINE;
                        } else {
                            menuFilterChipKind = null;
                        }
                    }
                    if (menuFilterChipKind != null) {
                        title3 = cVar.getTitle();
                        if (title3 == null) {
                            switch (a.f75214a[menuFilterChipKind.ordinal()]) {
                                case 1:
                                    title3 = "Veg";
                                    break;
                                case 2:
                                    title3 = "Non Veg";
                                    break;
                                case 3:
                                    title3 = "Pure Veg";
                                    break;
                                case 4:
                                    title3 = "EatRight";
                                    break;
                                case 5:
                                case 6:
                                    title3 = filterId2;
                                    break;
                                default:
                                    p.j();
                                    throw null;
                            }
                        } else {
                            if (StringsKt.T(title3)) {
                            }
                            if (title3 == null) {
                                switch (a.f75214a[menuFilterChipKind.ordinal()]) {
                                    case 1:
                                        title3 = "Veg";
                                        break;
                                    case 2:
                                        title3 = "Non Veg";
                                        break;
                                    case 3:
                                        title3 = "Pure Veg";
                                        break;
                                    case 4:
                                        title3 = "EatRight";
                                        break;
                                    case 5:
                                    case 6:
                                        title3 = filterId2;
                                        break;
                                    default:
                                        p.j();
                                        throw null;
                                }
                            }
                        }
                        lVar = new l(filterId2, title3, cVar.getDescription(), cVar.getIsSelected(), cVar.getDisplayImage(), cVar.getUnselectedDisplayImage(), menuFilterChipKind);
                    }
                } else if (cVar.getFilterType().isPureVegDisplay()) {
                    filterId2 = "PURE_VEG_DISPLAY";
                    if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_VEG_TOGGLE) {
                        menuFilterChipKind = MenuFilterChipKind.VEG;
                    } else if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_NON_VEG_TOGGLE) {
                        menuFilterChipKind = MenuFilterChipKind.NON_VEG;
                    } else if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_PURE_VEG_DISPLAY) {
                        menuFilterChipKind = MenuFilterChipKind.PURE_VEG;
                    } else if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED) {
                        menuFilterChipKind = MenuFilterChipKind.IMAGE_VIEW;
                    } else {
                        filterType = cVar.getFilterType();
                        menuFilterType = MenuFilterType.FILTER_TYPE_NORMAL;
                        if (filterType != menuFilterType) {
                            if (cVar.getFilterType() == menuFilterType) {
                                menuFilterChipKind = MenuFilterChipKind.INLINE;
                            } else {
                                menuFilterChipKind = null;
                            }
                        } else if (cVar.getFilterType() == menuFilterType) {
                            menuFilterChipKind = MenuFilterChipKind.INLINE;
                        } else {
                            menuFilterChipKind = null;
                        }
                    }
                    if (menuFilterChipKind != null) {
                        title3 = cVar.getTitle();
                        if (title3 == null) {
                            switch (a.f75214a[menuFilterChipKind.ordinal()]) {
                                case 1:
                                    title3 = "Veg";
                                    break;
                                case 2:
                                    title3 = "Non Veg";
                                    break;
                                case 3:
                                    title3 = "Pure Veg";
                                    break;
                                case 4:
                                    title3 = "EatRight";
                                    break;
                                case 5:
                                case 6:
                                    title3 = filterId2;
                                    break;
                                default:
                                    p.j();
                                    throw null;
                            }
                        } else {
                            if (StringsKt.T(title3)) {
                            }
                            if (title3 == null) {
                                switch (a.f75214a[menuFilterChipKind.ordinal()]) {
                                    case 1:
                                        title3 = "Veg";
                                        break;
                                    case 2:
                                        title3 = "Non Veg";
                                        break;
                                    case 3:
                                        title3 = "Pure Veg";
                                        break;
                                    case 4:
                                        title3 = "EatRight";
                                        break;
                                    case 5:
                                    case 6:
                                        title3 = filterId2;
                                        break;
                                    default:
                                        p.j();
                                        throw null;
                                }
                            }
                        }
                        lVar = new l(filterId2, title3, cVar.getDescription(), cVar.getIsSelected(), cVar.getDisplayImage(), cVar.getUnselectedDisplayImage(), menuFilterChipKind);
                    }
                }
                if (lVar != null) {
                    arrayList2.add(lVar);
                }
            }
            lVar = null;
            if (lVar != null) {
                arrayList2.add(lVar);
            }
        }
        List listB2 = bVar.a().b();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = listB2.iterator();
        while (it3.hasNext()) {
            in.swiggy.android.tejas.feature.menu.vegfilter.model.d tooltip2 = ((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it3.next()).getTooltip();
            String imageId3 = (tooltip2 == null || (imageId3 = tooltip2.getImageId()) == null || StringsKt.T(imageId3)) ? null : imageId3;
            if (imageId3 != null) {
                arrayList3.add(imageId3);
            }
        }
        ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            arrayList4.add(aVar2.invoke(it4.next()));
        }
        Set<String> setI0 = CollectionsKt.I0(arrayList4);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putStringSet("menu_filter_tooltip_asset_ids", setI0);
        editorEdit.apply();
        String widgetId2 = bVar.getWidgetId();
        widgetId2 = (StringsKt.T(widgetId2) || widgetId2.equals("null")) ? null : widgetId2;
        widgetId2 = widgetId2 == null ? androidx.camera.camera2.internal.l.i(this.b.f69877a, "menu_filter_") : widgetId2;
        String str7 = this.f75217d;
        boolean z6 = this.f75218e;
        String str8 = this.f75219f;
        boolean z7 = this.f75220g;
        boolean z8 = this.f75221h;
        a1 a1Var2 = this.o;
        List listB3 = bVar.a().b();
        if ((listB3 instanceof Collection) && listB3.isEmpty()) {
            th = th2;
            it = bVar.a().b().iterator();
            while (true) {
                if (it.hasNext()) {
                    in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar2 = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it.next();
                    tooltip = cVar2.getTooltip();
                    if (tooltip == null) {
                        triple = th;
                    } else {
                        if (StringsKt.T(filterId)) {
                        }
                        if (r5 == 0) {
                            triple = th;
                        } else {
                            it2 = arrayList2.iterator();
                            i2 = 0;
                            while (true) {
                                if (it2.hasNext()) {
                                    i2 = -1;
                                } else if (((l) it2.next()).f75269a.equalsIgnoreCase(r5)) {
                                    i2++;
                                }
                            }
                            if (i2 >= 0) {
                                triple = th;
                            } else {
                                triple = th;
                            }
                        }
                    }
                    if (triple != 0) {
                        it = it;
                    }
                } else {
                    triple = th;
                }
            }
            if (triple != 0) {
                r27 = th;
                arrayList = arrayList2;
            } else {
                str6 = (String) triple.f87271a;
                iIntValue = ((Number) triple.b).intValue();
                dVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.d) triple.f87272c;
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                arrayList = arrayList2;
                String strK = w.k("menu_filter_tooltip_frequency_threshold_", str6);
                tooltipFrequency = dVar.getTooltipFrequency();
                if (tooltipFrequency != null) {
                    iIntValue2 = 0;
                } else {
                    iIntValue2 = 0;
                }
                editorEdit2.putInt(strK, iIntValue2);
                editorEdit2.apply();
                imageId = dVar.getImageId();
                if (imageId != null) {
                    if (StringsKt.T(imageId)) {
                    }
                }
                if (r6 != 0) {
                    obj = (String) aVar2.invoke(r6);
                } else {
                    obj = th;
                }
                if (r6 == 0) {
                    z4 = false;
                } else {
                    ftueBehaviour = dVar.getFtueBehaviour();
                    if (ftueBehaviour != null) {
                        zE = Intrinsics.e(ftueBehaviour.getIsEnabled(), Boolean.TRUE);
                    } else {
                        zE = false;
                    }
                    if (zE) {
                        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                        if (CollectionsKt.N(u.g(sharedPreferences), obj)) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = false;
                    }
                }
                if (z4) {
                    sVar = new r(str6, iIntValue, r6);
                } else {
                    title = dVar.getTitle();
                    if (title != null) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                    }
                    r27 = th;
                }
                r27 = sVar;
            }
        } else {
            Iterator it5 = listB3.iterator();
            while (true) {
                if (it5.hasNext()) {
                    in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar3 = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it5.next();
                    th = th2;
                    if (cVar3.getFilterType() != MenuFilterType.FILTER_TYPE_NORMAL || !cVar3.getIsSelected()) {
                        th2 = th;
                    }
                } else {
                    th = th2;
                    it = bVar.a().b().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar4 = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it.next();
                            tooltip = cVar4.getTooltip();
                            if (tooltip == null && (filterId = cVar4.getFilterId()) != null) {
                                r5 = StringsKt.T(filterId) ? th : filterId;
                                if (r5 == 0) {
                                    triple = th;
                                } else {
                                    it2 = arrayList2.iterator();
                                    i2 = 0;
                                    while (true) {
                                        if (it2.hasNext()) {
                                            i2 = -1;
                                        } else if (((l) it2.next()).f75269a.equalsIgnoreCase(r5)) {
                                            i2++;
                                        }
                                    }
                                    if (i2 >= 0 || !tooltip.getEnabled() || (((title2 = tooltip.getTitle()) == null || StringsKt.T(title2)) && ((imageId2 = tooltip.getImageId()) == null || StringsKt.T(imageId2)))) {
                                        triple = th;
                                    } else {
                                        triple = new Triple(r5, Integer.valueOf(i2), tooltip);
                                    }
                                }
                            } else {
                                triple = th;
                            }
                            if (triple != 0) {
                                it = it;
                            }
                        } else {
                            triple = th;
                        }
                    }
                    if (triple != 0) {
                        str6 = (String) triple.f87271a;
                        iIntValue = ((Number) triple.b).intValue();
                        dVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.d) triple.f87272c;
                        SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                        arrayList = arrayList2;
                        String strK2 = w.k("menu_filter_tooltip_frequency_threshold_", str6);
                        tooltipFrequency = dVar.getTooltipFrequency();
                        if (tooltipFrequency != null || (intOrNull = StringsKt.toIntOrNull(tooltipFrequency)) == null) {
                            iIntValue2 = 0;
                        } else {
                            iIntValue2 = intOrNull.intValue();
                        }
                        editorEdit3.putInt(strK2, iIntValue2);
                        editorEdit3.apply();
                        imageId = dVar.getImageId();
                        if (imageId != null) {
                            r6 = StringsKt.T(imageId) ? th : imageId;
                        }
                        if (r6 != 0) {
                            obj = (String) aVar2.invoke(r6);
                        } else {
                            obj = th;
                        }
                        if (r6 == 0) {
                            z4 = false;
                        } else {
                            ftueBehaviour = dVar.getFtueBehaviour();
                            if (ftueBehaviour != null) {
                                zE = Intrinsics.e(ftueBehaviour.getIsEnabled(), Boolean.TRUE);
                            } else {
                                zE = false;
                            }
                            if (zE) {
                                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = u.f54442a;
                                if (CollectionsKt.N(u.g(sharedPreferences), obj) || !u.b(CKToolTipType.MENU_DYNAMIC_FILTER) || u.f54445e) {
                                    z4 = false;
                                } else {
                                    IFeatureFlags iFeatureFlags2 = this.n;
                                    str6.getClass();
                                    iFeatureFlags2.getClass();
                                    if (o1.b(z.c(ToolTipType.MENU_DYNAMIC_FILTER), sharedPreferences, iFeatureFlags2, str6) != null) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            sVar = new r(str6, iIntValue, r6);
                        } else {
                            title = dVar.getTitle();
                            if (title != null || StringsKt.T(title)) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5 && a1Var2.a(str6, dVar, sharedPreferences)) {
                                String title4 = dVar.getTitle();
                                if (title4 == null) {
                                    com.google.gson.internal.c.t("Required value was null.");
                                    throw th;
                                }
                                sVar = new s(str6, iIntValue, title4, false);
                            } else {
                                r27 = th;
                            }
                        }
                        r27 = sVar;
                    }
                }
                r27 = th;
                arrayList = arrayList2;
            }
        }
        q0 q0VarA = i.a(new k(widgetId2, new k2(1.0f), l2.b, new j(str7, z6, str8, z7, z8, arrayList, r27)));
        this.s = q0VarA;
        this.t = i.d(q0VarA);
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        q qVarA = n.a(g.c(w1VarD, m.f88127a.f87714d));
        this.u = qVarA;
        ?? r3 = th;
        n.w(qVarA, r3, r3, new MenuFilterBadgeViewModel$1(this, r3), 3);
    }

    public static String g(String str) {
        return o6.o(com.airbnb.lottie.compose.a.m("\\s", str, "-"));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        n.h(this.u, null);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.t;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String str;
        String str2;
        MenuFilterChipKind menuFilterChipKind;
        Function1 function1 = this.b.p;
        bVar.getClass();
        boolean zEquals = bVar.equals(in.swiggy.android.widget.menu.filter.badge.compose.kit.g.f75254a);
        b2 b2Var = this.f75225l;
        if (zEquals) {
            b2Var.f69854a.a(new h1("menu_common_components_open_search", null, null, null, null, null, null, null, 254));
            return;
        }
        if (bVar.equals(in.swiggy.android.widget.menu.filter.badge.compose.kit.e.f75252a)) {
            in.swiggy.android.analytics.interfaces.a aVar = this.f75224k;
            aVar.d(aVar.q("menu", "click-voice-search-mic", "", "", ""));
            b2Var.f69854a.a(new h1("menu_common_components_open_voice_search", null, null, null, null, null, null, null, 254));
            return;
        }
        boolean z = bVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.d;
        q0 q0Var = this.s;
        if (!z) {
            if (bVar.equals(in.swiggy.android.widget.menu.filter.badge.compose.kit.b.f75248a)) {
                o();
                Object value = q0Var.getValue();
                k kVar = value instanceof k ? (k) value : null;
                if (kVar == null) {
                    return;
                }
                j jVar = kVar.f75267f;
                List<l> list = jVar.f75262f;
                ArrayList arrayList = new ArrayList(b0.q(list, 10));
                for (l lVarA : list) {
                    if (lVarA.f75274g != MenuFilterChipKind.PURE_VEG) {
                        lVarA = l.a(lVarA, null, false, 119);
                    }
                    arrayList.add(lVarA);
                }
                q0Var.l(null, k.n(kVar, j.a(jVar, arrayList, null, 95)));
                b2Var.f69854a.a(new h1("menu_common_components_filter_selection_changed", null, kotlin.collections.p0.e(new Pair("selected_filter_ids", new ArrayList())), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT));
                return;
            }
            if (bVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.i) {
                in.swiggy.android.widget.menu.filter.badge.compose.kit.i iVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.i) bVar;
                function1.invoke(new in.swiggy.android.widget.menu.filter.badge.compose.kit.p(iVar.f75256a, iVar.b, iVar.f75257c));
                return;
            }
            if (bVar instanceof f) {
                f fVar = (f) bVar;
                if (this.r) {
                    return;
                }
                t tVarI = i();
                r rVar = tVarI instanceof r ? (r) tVarI : null;
                if (rVar != null && Intrinsics.e(rVar.f75280a, fVar.f75253a) && Intrinsics.e(rVar.f75281c, fVar.b)) {
                    function1.invoke(new in.swiggy.android.widget.menu.filter.badge.compose.kit.m(new in.swiggy.android.widget.animated.carousel.compose.factory.a(17, this, fVar)));
                    return;
                }
                return;
            }
            if (bVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.h) {
                String str3 = ((in.swiggy.android.widget.menu.filter.badge.compose.kit.h) bVar).f75255a;
                t tVarI2 = i();
                s sVar = tVarI2 instanceof s ? (s) tVarI2 : null;
                if (sVar == null || !Intrinsics.e(sVar.f75282a, str3) || sVar.f75284d) {
                    return;
                }
                function1.invoke(new in.swiggy.android.widget.menu.filter.badge.compose.kit.m(new in.swiggy.android.widget.dish.compose.factory.j(11, this, str3, sVar)));
                return;
            }
            if (bVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.c) {
                String str4 = ((in.swiggy.android.widget.menu.filter.badge.compose.kit.c) bVar).f75249a;
                t tVarI3 = i();
                if (tVarI3 == null) {
                    return;
                }
                if (str4 == null || Intrinsics.e(tVarI3.a(), str4)) {
                    if ((tVarI3 instanceof s) && ((s) tVarI3).f75284d) {
                        p(null);
                    }
                    function1.invoke(in.swiggy.android.widget.menu.filter.badge.compose.kit.n.f75276a);
                    return;
                }
                return;
            }
            return;
        }
        in.swiggy.android.widget.menu.filter.badge.compose.kit.d dVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.d) bVar;
        String str5 = dVar.f75250a;
        boolean z2 = dVar.b;
        String str6 = dVar.f75251c;
        o();
        Object value2 = q0Var.getValue();
        k kVar2 = value2 instanceof k ? (k) value2 : null;
        if (kVar2 == null) {
            return;
        }
        j jVar2 = kVar2.f75267f;
        List list2 = jVar2.f75262f;
        Iterator it = list2.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((l) it.next()).f75269a.equals(str5)) {
                break;
            } else {
                i2++;
            }
        }
        int i3 = i2;
        if (i3 < 0) {
            return;
        }
        l lVar = (l) list2.get(i3);
        if (str6 == null) {
            str6 = str5;
        } else {
            if (lVar.f75274g != MenuFilterChipKind.VEG || (!str6.equalsIgnoreCase(MenuItem.VEG) && !str6.equalsIgnoreCase(MenuItem.EGG))) {
                str6 = null;
            }
            if (str6 == null) {
                str6 = str5;
            }
        }
        List<l> list3 = list2;
        ArrayList arrayList2 = new ArrayList(b0.q(list3, 10));
        for (l lVarA2 : list3) {
            int i4 = i3;
            if (lVarA2.f75269a.equals(str5)) {
                lVarA2 = l.a(lVarA2, str6, z2, 118);
            } else {
                if (z2) {
                    MenuFilterChipKind menuFilterChipKind2 = lVar.f75274g;
                    str = str6;
                    MenuFilterChipKind menuFilterChipKind3 = MenuFilterChipKind.VEG;
                    str2 = str5;
                    if ((menuFilterChipKind2 == menuFilterChipKind3 || menuFilterChipKind2 == MenuFilterChipKind.NON_VEG) && ((menuFilterChipKind = lVarA2.f75274g) == menuFilterChipKind3 || menuFilterChipKind == MenuFilterChipKind.NON_VEG)) {
                        lVarA2 = l.a(lVarA2, null, false, 119);
                    }
                    arrayList2.add(lVarA2);
                    i3 = i4;
                    str6 = str;
                    str5 = str2;
                }
                arrayList2.add(lVarA2);
                i3 = i4;
                str6 = str;
                str5 = str2;
            }
            str = str6;
            str2 = str5;
            arrayList2.add(lVarA2);
            i3 = i4;
            str6 = str;
            str5 = str2;
        }
        int i5 = i3;
        q0Var.l(null, k.n(kVar2, j.a(jVar2, arrayList2, null, 95)));
        ArrayList<l> arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            l lVar2 = (l) obj;
            if (lVar2.f75271d && lVar2.f75274g != MenuFilterChipKind.PURE_VEG) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (l lVar3 : arrayList3) {
            MenuFilterChipKind menuFilterChipKind4 = lVar3.f75274g;
            String str7 = lVar3.f75269a;
            f0.u((menuFilterChipKind4 == MenuFilterChipKind.VEG && str7.equalsIgnoreCase(MenuItem.EGG)) ? a0.j(MenuItem.VEG, MenuItem.EGG) : z.c(str7), arrayList4);
        }
        b2Var.f69854a.a(new h1("menu_common_components_filter_selection_changed", null, kotlin.collections.p0.e(new Pair("selected_filter_ids", new ArrayList(arrayList4))), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT));
        String strH = h(arrayList2);
        Map map = this.p;
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f75224k;
        aVar2.d(aVar2.s("menu", "click-filter-apply", this.f75216c, i5 + 1, strH, map));
    }

    public final String h(List list) {
        Object objJ;
        List<l> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (l lVar : list2) {
            MenuFilterChipKind menuFilterChipKind = lVar.f75274g;
            boolean z = lVar.f75271d;
            String str = lVar.f75269a;
            if (menuFilterChipKind == MenuFilterChipKind.VEG && z) {
                boolean zEqualsIgnoreCase = str.equalsIgnoreCase(MenuItem.EGG);
                String str2 = this.f75222i;
                objJ = zEqualsIgnoreCase ? a0.j(str2, this.f75223j) : z.c(str2);
            } else {
                objJ = EmptyList.f87280a;
            }
            int[] iArr = a.f75214a;
            int i2 = iArr[menuFilterChipKind.ordinal()];
            String strConcat = i2 != 1 ? i2 != 2 ? "select-".concat(g(lVar.b)) : "toggle-non-veg" : "toggle-veg";
            int i3 = iArr[menuFilterChipKind.ordinal()];
            arrayList.add(kotlin.jvm.internal.m.t().c(kotlin.collections.p0.g(new Pair("filter_name", strConcat), new Pair("filter_id", (i3 == 1 || i3 == 2) ? "toggle-".concat(g(str)) : "select-".concat(g(str))), new Pair("dropdown_value", objJ), new Pair("select_value", x0.k(String.valueOf(z))))));
        }
        return w.D("{\"filters\":", CollectionsKt.b0(arrayList, null, "[", "]", null, 57), "}");
    }

    public final t i() {
        j jVar;
        Object value = this.s.getValue();
        k kVar = value instanceof k ? (k) value : null;
        if (kVar == null || (jVar = kVar.f75267f) == null) {
            return null;
        }
        return jVar.f75263g;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        j jVar;
        if (this.q) {
            return;
        }
        this.q = true;
        Object value = this.s.getValue();
        List list = null;
        k kVar = value instanceof k ? (k) value : null;
        if (kVar != null && (jVar = kVar.f75267f) != null) {
            list = jVar.f75262f;
        }
        if (list == null) {
            list = EmptyList.f87280a;
        }
        String strH = h(list);
        Map map = this.p;
        in.swiggy.android.analytics.interfaces.a aVar = this.f75224k;
        aVar.a(aVar.s("menu", "impression-filter-load", this.f75216c, 9999, strH, map));
        if (this.f75221h) {
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f75224k;
            aVar2.a(aVar2.q("menu", "impression-voice-search-mic", "", "", ""));
        }
    }

    public final void o() {
        if (i() == null) {
            return;
        }
        p(null);
        this.b.p.invoke(in.swiggy.android.widget.menu.filter.badge.compose.kit.n.f75276a);
    }

    public final void p(s sVar) {
        q0 q0Var = this.s;
        Object value = q0Var.getValue();
        k kVar = value instanceof k ? (k) value : null;
        if (kVar == null) {
            return;
        }
        k kVarN = k.n(kVar, j.a(kVar.f75267f, null, sVar, 63));
        q0Var.getClass();
        q0Var.l(null, kVarN);
    }
}
