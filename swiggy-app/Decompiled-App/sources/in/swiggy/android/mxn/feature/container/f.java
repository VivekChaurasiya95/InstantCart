package in.swiggy.android.mxn.feature.container;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.transition.o;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.discovery.usecases.e0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.container.model.ContainerBackground;
import in.swiggy.android.tejas.commons.container.model.ContainerData;
import in.swiggy.android.tejas.commons.container.model.ImageToolTip;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DinersoneSectionType;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mvvm.lifecycle.a {
    public int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f58445a;
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f58446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f58447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f58448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f58449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f58450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mxn.grid.nativemxn.j f58451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.mxn.feature.container.model.b f58452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ContainerData f58453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f58454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f58455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f58456m;
    public boolean n;
    public boolean o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public int s;
    public final ObservableArrayList t;
    public final HashMap u;
    public boolean v;
    public e0 w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public f(in.swiggy.android.tejas.feature.container.model.a aVar, String str, BusinessLine businessLine) {
        aVar.getClass();
        str.getClass();
        businessLine.getClass();
        this.f58445a = businessLine;
        this.f58453j = aVar.a();
        this.f58455l = true;
        this.f58456m = true;
        this.n = true;
        this.o = true;
        this.p = LazyKt.lazy(new e(this, 1));
        this.q = LazyKt.lazy(new e(this, 2));
        this.r = LazyKt.lazy(new e(this, 3));
        this.s = -1;
        this.t = new ObservableArrayList();
        this.u = new HashMap();
        this.x = LazyKt.lazy(new e(this, 4));
        this.y = LazyKt.lazy(new e(this, 5));
        this.z = LazyKt.lazy(new e(this, 6));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006d A[PHI: r1
  0x006d: PHI (r1v7 java.lang.String) = (r1v6 java.lang.String), (r1v13 java.lang.String) binds: [B:39:0x0081, B:29:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    public final in.swiggy.android.mxn.feature.container.model.b F0() {
        String lottieUrl;
        String str;
        in.swiggy.android.dls.imageloading.e eVarK0;
        in.swiggy.android.dls.imageloading.e eVarK1;
        Padding containerPadding;
        Padding containerPadding2;
        Long startDelay;
        Long duration;
        ImageToolTip imageToolTip;
        ImageToolTip imageToolTip2;
        ImageToolTip imageToolTip3;
        in.swiggy.android.mxn.feature.container.model.b bVar = this.f58452i;
        if (bVar != null) {
            return bVar;
        }
        boolean z = this.o;
        ContainerData containerData = this.f58453j;
        if (z) {
            ContainerBackground background = containerData.getBackground();
            Integer numValueOf = background != null ? Integer.valueOf(background.getFrequencyCapping()) : null;
            if (numValueOf == null || numValueOf.intValue() == 0) {
                ContainerBackground background2 = containerData.getBackground();
                if (background2 == null || (lottieUrl = background2.getLottieUrl()) == null) {
                    str = "";
                } else {
                    str = lottieUrl;
                }
            } else {
                ContainerBackground background3 = containerData.getBackground();
                if (o.A(background3 != null ? background3.getLottieUrl() : null)) {
                    SharedPreferences sharedPreferences = this.f58449f;
                    if (sharedPreferences == null) {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                    int i2 = sharedPreferences.getInt("container_widget_lottie_cap", 0);
                    if (i2 < numValueOf.intValue()) {
                        int i3 = i2 + 1;
                        SharedPreferences sharedPreferences2 = this.f58449f;
                        if (sharedPreferences2 == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        sharedPreferences2.edit().putInt("container_widget_lottie_cap", i3).apply();
                        ContainerBackground background4 = containerData.getBackground();
                        if (background4 != null && (lottieUrl = background4.getLottieUrl()) != null) {
                            str = lottieUrl;
                        }
                    }
                }
                str = "";
            }
        } else {
            str = "";
        }
        int i4 = this.A;
        k kVar = this.f58448e;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        int iN = kVar.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_128dp);
        boolean z2 = !(str.length() == 0);
        if (str.length() == 0 && this.v) {
            i4 = iN;
        }
        in.swiggy.android.commons.utils.contextservice.c cVarI0 = I0();
        ContainerBackground background5 = containerData.getBackground();
        int iQ = com.google.android.play.core.appupdate.b.Q((background5 == null || (imageToolTip3 = background5.getImageToolTip()) == null) ? 0.0f : imageToolTip3.getWidth(), ((in.swiggy.android.commons.utils.contextservice.b) cVarI0).f31949a);
        in.swiggy.android.commons.utils.contextservice.c cVarI1 = I0();
        ContainerBackground background6 = containerData.getBackground();
        int iQ2 = com.google.android.play.core.appupdate.b.Q((background6 == null || (imageToolTip2 = background6.getImageToolTip()) == null) ? 0.0f : imageToolTip2.getHeight(), ((in.swiggy.android.commons.utils.contextservice.b) cVarI1).f31949a);
        in.swiggy.android.mxn.feature.container.model.c cVar = new in.swiggy.android.mxn.feature.container.model.c(in.swiggy.android.dlsutils.e.c(containerData.getContainerHeader().getTitleStyle().getColor(), "text_color_high_emphasis"), androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(containerData.getContainerHeader().getTitleStyle().getFont(), null)), containerData.getContainerHeader().getTitle());
        in.swiggy.android.mxn.feature.container.model.c cVar2 = new in.swiggy.android.mxn.feature.container.model.c(in.swiggy.android.dlsutils.e.c(containerData.getContainerHeader().getSubtitleStyle().getColor(), "text_color_high_emphasis"), androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(containerData.getContainerHeader().getSubtitleStyle().getFont(), null)), containerData.getContainerHeader().getSubtitle());
        if (this.o) {
            ContainerBackground background7 = containerData.getBackground();
            eVarK0 = K0(background7 != null ? background7.getImageUrl() : null);
        } else {
            eVarK0 = null;
        }
        if (this.n) {
            ContainerBackground background8 = containerData.getBackground();
            eVarK1 = K0((background8 == null || (imageToolTip = background8.getImageToolTip()) == null) ? null : imageToolTip.getImageUrl());
        } else {
            eVarK1 = null;
        }
        boolean z3 = this.f58454k;
        ContainerAnimation animation = containerData.getAnimation();
        long jLongValue = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
        long jLongValue2 = (animation == null || (duration = animation.getDuration()) == null) ? 2000L : duration.longValue();
        ContainerAnimation animation2 = containerData.getAnimation();
        if (animation2 != null && (startDelay = animation2.getStartDelay()) != null) {
            jLongValue = startDelay.longValue();
        }
        in.swiggy.android.mxn.feature.container.model.a aVar = new in.swiggy.android.mxn.feature.container.model.a(jLongValue2, jLongValue);
        boolean z4 = this.v;
        ContainerStyle style = containerData.getStyle();
        float top = (style == null || (containerPadding2 = style.getContainerPadding()) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : containerPadding2.getTop();
        ContainerStyle style2 = containerData.getStyle();
        float bottom = (style2 == null || (containerPadding = style2.getContainerPadding()) == null) ? 40.0f : containerPadding.getBottom();
        ContainerStyle style3 = containerData.getStyle();
        String containerColor = style3 != null ? style3.getContainerColor() : null;
        in.swiggy.android.mxn.grid.nativemxn.j jVar = this.f58451h;
        if (jVar == null) {
            Intrinsics.l("gridWidgetViewProviderV2");
            throw null;
        }
        in.swiggy.android.mxn.feature.container.model.b bVar2 = new in.swiggy.android.mxn.feature.container.model.b(cVar, cVar2, str, aVar, eVarK0, eVarK1, iQ, iQ2, this.t, z4, Integer.valueOf(i4), top, bottom, containerColor, z2, this.f58455l, this.f58456m, Integer.valueOf(iN), new e(this, 0), z3, jVar.a());
        this.f58452i = bVar2;
        return bVar2;
    }

    public final in.swiggy.android.commons.utils.contextservice.c I0() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f58447d;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.dls.imageloading.e K0(String str) {
        j jVar = this.b;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(jVar, BusinessLine.Dineout, null, null, false, false, 958);
        i iVar = this.f58446c;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        g gVarC = i.c(iVar, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
        if (str == null) {
            str = "";
        }
        try {
            if (StringsKt.K(str, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                str = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
            }
        } catch (Exception unused) {
        }
        return new in.swiggy.android.dls.imageloading.e(str, aVarA, gVarC);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        float fD;
        float fD2;
        Object next;
        CardGrid cardGrid;
        ObservableArrayList observableArrayList = this.t;
        if (observableArrayList.isEmpty()) {
            Iterator<T> it = this.f58453j.getListingCardEntity().iterator();
            while (it.hasNext()) {
                ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
                this.s++;
                dagger.a aVar = this.f58450g;
                in.swiggy.swiggy.mxn_kit.common.d dVar = null;
                if (aVar == null) {
                    Intrinsics.l("viewModelFactory");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj, this.s, listingCardEntity, observableArrayList, this.u, this.f58445a, null, null, 96);
                boolean z = aVarB instanceof in.swiggy.android.mxn.grid.basevm.d;
                in.swiggy.android.mxn.grid.basevm.d dVar2 = z ? (in.swiggy.android.mxn.grid.basevm.d) aVarB : null;
                in.swiggy.android.mvvm.e eVar = dVar2 != null ? dVar2.b : null;
                in.swiggy.android.mxn.grid.basevm.d dVar3 = z ? (in.swiggy.android.mxn.grid.basevm.d) aVarB : null;
                GridLayout gridLayout = dVar3 != null ? dVar3.T : null;
                in.swiggy.android.mxn.grid.basevm.d dVar4 = z ? (in.swiggy.android.mxn.grid.basevm.d) aVarB : null;
                GridWidgetItem widgetItem = (dVar4 == null || (cardGrid = dVar4.G) == null) ? null : cardGrid.getWidgetItem();
                if (widgetItem != null) {
                    int i2 = 0;
                    if (widgetItem instanceof GridGenericDinersoneRestaurantSection) {
                        GridGenericDinersoneRestaurantSection gridGenericDinersoneRestaurantSection = (GridGenericDinersoneRestaurantSection) widgetItem;
                        DinersoneSectionType widgetType = gridGenericDinersoneRestaurantSection.getWidgetType();
                        if (widgetType == DinersoneSectionType.NEARBY_PAY_CX_SINGLE_DINERSONE_RESTAURANTS) {
                            this.v = true;
                            this.A = ((Number) this.z.getF87262a()).intValue();
                        }
                        if (widgetType == DinersoneSectionType.NEARBY_PAY_CX_DINERSONE_RESTAURANTS) {
                            Iterator<T> it2 = gridGenericDinersoneRestaurantSection.getRestaurants().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                                DinersoneRestaurantEntity dinersoneRestaurantEntity = (DinersoneRestaurantEntity) next;
                                CTA secondaryCta = dinersoneRestaurantEntity.getSecondaryCta();
                                String link = secondaryCta != null ? secondaryCta.getLink() : null;
                                if (link != null && link.length() != 0) {
                                    CTA secondaryCta2 = dinersoneRestaurantEntity.getSecondaryCta();
                                    String text = secondaryCta2 != null ? secondaryCta2.getText() : null;
                                    if (text != null && text.length() != 0) {
                                        break;
                                    }
                                }
                            }
                            int iIntValue = ((DinersoneRestaurantEntity) next) != null ? ((Number) this.x.getF87262a()).intValue() : ((Number) this.y.getF87262a()).intValue();
                            dVar = gridLayout != null ? new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, gridGenericDinersoneRestaurantSection.getStyle().getWidth(), gridGenericDinersoneRestaurantSection.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24) : null;
                            if (eVar != null) {
                                eVar.g(dVar);
                            }
                            this.A = iIntValue + (dVar != null ? dVar.d() : 0);
                            this.v = false;
                        }
                    } else if (widgetItem instanceof DineoutRestaurantSection) {
                        if (gridLayout != null) {
                            DineoutRestaurantSection dineoutRestaurantSection = (DineoutRestaurantSection) widgetItem;
                            dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, dineoutRestaurantSection.getItemStyle().getWidth(), dineoutRestaurantSection.getItemStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                        }
                        if (eVar != null) {
                            eVar.g(dVar);
                        }
                        this.A = com.google.android.play.core.appupdate.b.Q(68.0f, ((in.swiggy.android.commons.utils.contextservice.b) I0()).f31949a) + (dVar != null ? dVar.d() : 0);
                        this.v = false;
                    } else if (widgetItem instanceof in.swiggy.android.tejas.feature.listing.grid.a) {
                        in.swiggy.android.tejas.feature.listing.grid.a aVar2 = (in.swiggy.android.tejas.feature.listing.grid.a) widgetItem;
                        dVar = gridLayout != null ? new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, aVar2.getStyle().getWidth(), aVar2.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24) : null;
                        if (eVar != null) {
                            eVar.g(dVar);
                        }
                        if (this.o) {
                            if (dVar != null) {
                                fD = dVar.d() * 2;
                                fD2 = in.swiggy.android.utils.k.d(100.0f, I0());
                                i2 = (int) (fD2 + fD);
                            }
                        } else if (dVar != null) {
                            fD = dVar.d() * 2;
                            fD2 = in.swiggy.android.utils.k.d(86.0f, I0());
                            i2 = (int) (fD2 + fD);
                        }
                        this.A = i2;
                    }
                }
                observableArrayList.add(aVarB);
            }
        }
    }
}
