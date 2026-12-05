package in.swiggy.android.blpathways.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidget;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.discovery.usecases.u1;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieProperties;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes3.dex */
public class c extends in.swiggy.android.mvvm.aarch.a implements i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f30744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f30745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f30746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f30747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f30748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f30749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f30750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.blpathways.model.c f30751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f30752m;
    public final in.swiggy.android.blpathways.analytics.a n;
    public final BlPathwaysWidget.ViewType o;
    public final boolean p;
    public in.swiggy.android.discovery.utils.j q;
    public boolean r;
    public in.swiggy.android.feature.home.c s;
    public List t;
    public in.swiggy.android.blpathways.cache.f u;
    public final Lazy v;
    public final ObservableField w;

    public c(int i2, in.swiggy.android.commonsui.utils.dls.i iVar, j jVar, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, Function1 function1, dagger.b bVar, Function0 function0, in.swiggy.android.cappingsdk.b bVar2, in.swiggy.android.tejas.feature.blpathways.model.c cVar2, ObservableBoolean observableBoolean, kotlin.jvm.functions.d dVar, Function0 function2, ArrayList arrayList, IFeatureFlags iFeatureFlags, in.swiggy.android.blpathways.analytics.a aVar, BlPathwaysWidget.ViewType viewType, boolean z) {
        iVar.getClass();
        jVar.getClass();
        cVar.getClass();
        businessLine.getClass();
        bVar.getClass();
        function0.getClass();
        bVar2.getClass();
        dVar.getClass();
        function2.getClass();
        arrayList.getClass();
        iFeatureFlags.getClass();
        viewType.getClass();
        this.f30743d = i2;
        this.f30744e = iVar;
        this.f30745f = jVar;
        this.f30746g = cVar;
        this.f30747h = businessLine;
        this.f30748i = function1;
        this.f30749j = function0;
        this.f30750k = bVar2;
        this.f30751l = cVar2;
        this.f30752m = observableBoolean;
        this.n = aVar;
        this.o = viewType;
        this.p = z;
        in.swiggy.android.pagination.d dVar2 = new in.swiggy.android.pagination.d(arrayList, BusinessLine.Food, function2, function0, null);
        in.swiggy.android.discovery.utils.j jVar2 = new in.swiggy.android.discovery.utils.j(dVar2, new com.mixpanel.android.util.b(iFeatureFlags), new u1(dVar));
        bVar.injectMembers(dVar2);
        this.q = jVar2;
        this.r = true;
        this.v = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 8));
        this.w = new ObservableField(R3(""));
    }

    @Override // in.swiggy.android.blpathways.viewmodel.i
    public final void C3(String str, boolean z) {
        str.getClass();
        ObservableField observableField = this.w;
        in.swiggy.android.blpathways.datamodel.g gVar = (in.swiggy.android.blpathways.datamodel.g) observableField.b;
        if (!Intrinsics.e(gVar != null ? gVar.f30594f : null, str) || z) {
            observableField.f(R3(str));
            observableField.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    public final in.swiggy.android.blpathways.datamodel.g R3(String str) {
        Object next;
        in.swiggy.android.blpathways.datamodel.a aVarS3;
        Object next2;
        Object next3;
        in.swiggy.android.blpathways.datamodel.c cVarS3;
        in.swiggy.android.blpathways.datamodel.c cVar;
        int i2;
        String strW3;
        TextStyleV2 textStyleV2;
        float f2;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar2 = this.f30751l;
        GridMediaSection gridMediaSectionG = cVar2.g();
        if (gridMediaSectionG == null) {
            aVarS3 = null;
        } else {
            Iterator<T> it = gridMediaSectionG.getInfo().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(next instanceof GridImageItem));
            GridImageItem gridImageItem = next instanceof GridImageItem ? (GridImageItem) next : null;
            if (gridImageItem == null) {
                aVarS3 = null;
            } else {
                aVarS3 = S3(gridImageItem, gridMediaSectionG, str, X3());
            }
        }
        GridMediaSection gridMediaSectionH = cVar2.h();
        if (gridMediaSectionH == null) {
            cVar = null;
        } else {
            Iterator<T> it2 = gridMediaSectionH.getInfo().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!(next2 instanceof RemoteLottieEntity));
            RemoteLottieEntity remoteLottieEntity = next2 instanceof RemoteLottieEntity ? (RemoteLottieEntity) next2 : null;
            RemoteLottieItem data = remoteLottieEntity != null ? remoteLottieEntity.getData() : null;
            Iterator<T> it3 = gridMediaSectionH.getInfo().iterator();
            do {
                if (!it3.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it3.next();
            } while (!(next3 instanceof GridImageItem));
            GridImageItem gridImageItem2 = next3 instanceof GridImageItem ? (GridImageItem) next3 : null;
            if (data == null && gridImageItem2 == null) {
                cVar = null;
            } else {
                if (data != null) {
                    String lottieUrl = data.getLottieUrl();
                    RemoteLottieProperties remoteLottieProperties = data.getRemoteLottieProperties();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    List<DynamicInfoV2> dynamicInfoV2 = data.getDynamicInfoV2();
                    ArrayList<DynamicInfoV2> arrayList = new ArrayList();
                    for (Object obj : dynamicInfoV2) {
                        if (((DynamicInfoV2) obj).getDynamicValue() instanceof DynamicValue.Value) {
                            arrayList.add(obj);
                        }
                    }
                    for (DynamicInfoV2 dynamicInfoV3 : arrayList) {
                        String key = dynamicInfoV3.getKey();
                        DynamicValue dynamicValue = dynamicInfoV3.getDynamicValue();
                        dynamicValue.getClass();
                        linkedHashMap.put(key, ((DynamicValue.Value) dynamicValue).getValue());
                    }
                    int iU3 = U3(gridMediaSectionH.getStyle());
                    int iT3 = T3(gridMediaSectionH.getStyle());
                    int repeatCount = remoteLottieProperties.getRepeatCount();
                    int i3 = b.f30742a[remoteLottieProperties.getRepeatMode().ordinal()];
                    if (i3 == 1) {
                        i2 = 2;
                    } else {
                        if (i3 != 2) {
                            p.j();
                            return null;
                        }
                        i2 = 1;
                    }
                    cVarS3 = new in.swiggy.android.blpathways.datamodel.b(lottieUrl, iU3, iT3, linkedHashMap, repeatCount, i2);
                } else if (gridImageItem2 != null) {
                    cVarS3 = S3(gridImageItem2, gridMediaSectionH, str, "#FF5200");
                } else {
                    cVar = null;
                }
                cVar = cVarS3;
            }
        }
        int length = str.length();
        ObservableBoolean observableBoolean = this.f30752m;
        if (length == 0) {
            strW3 = (observableBoolean.b && in.swiggy.android.nux.loginlimit.h.I(cVar2.c())) ? "#FDD06D" : observableBoolean.b ? W3() : Y3();
        } else {
            strW3 = str;
        }
        boolean z = observableBoolean.b;
        if (z) {
            textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BLACK;
        } else {
            if (z) {
                p.j();
                return null;
            }
            textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
        }
        TextStyleV2 textStyleV3 = textStyleV2;
        if (z) {
            f2 = 1.0f;
        } else {
            if (z) {
                p.j();
                return null;
            }
            f2 = 0.7f;
        }
        float f3 = f2;
        String strK = cVar2.k();
        strK.getClass();
        int i4 = this.f30743d;
        if (i4 < 0) {
            i4 = 0;
        }
        if (strK.length() > i4) {
            strK = b0.I(i4, strK).concat("...");
        }
        in.swiggy.android.blpathways.datamodel.g gVar = new in.swiggy.android.blpathways.datamodel.g(aVarS3, new in.swiggy.android.blpathways.datamodel.e(strK, cVar2.b(), this.f30743d, strW3, textStyleV3, f3, this instanceof g), cVar, new BlPathwaysItemViewModel$buildDataModel$1(0, this, c.class, "onImpression", "onImpression()V", 0), new BlPathwaysItemViewModel$buildDataModel$2(0, this, c.class, "handleFrequencyCapping", "handleFrequencyCapping()V", 0));
        gVar.f30594f = str;
        return gVar;
    }

    public final in.swiggy.android.blpathways.datamodel.a S3(GridImageItem gridImageItem, GridMediaSection gridMediaSection, String str, String str2) {
        String strV3;
        int iU3 = U3(gridMediaSection.getStyle());
        int iT3 = T3(gridMediaSection.getStyle());
        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(this.f30744e, 0, false, null, false, 30);
        in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(this.f30745f, this.f30747h, Integer.valueOf(iU3), Integer.valueOf(iT3), false, false, 930);
        ObservableBoolean observableBoolean = this.f30752m;
        float f2 = observableBoolean.b ? 1.0f : 0.8f;
        if (str.length() != 0) {
            strV3 = str;
        } else if (observableBoolean.b && in.swiggy.android.nux.loginlimit.h.I(this.f30751l.c())) {
            strV3 = "#FDD06D";
        } else {
            strV3 = observableBoolean.b ? V3() : str2;
        }
        return new in.swiggy.android.blpathways.datamodel.a(new in.swiggy.android.dls.imageloading.e(gridImageItem.getImageId(), aVarA, gVarC), com.facebook.appevents.internal.e.Q(strV3, 0), iU3, iT3, f2);
    }

    public final int T3(ItemStyle itemStyle) {
        return b.b[itemStyle.getHeight().getType().ordinal()] == 1 ? (int) (itemStyle.getHeight().getValue() * U3(itemStyle)) : com.google.android.play.core.appupdate.b.Q(itemStyle.getHeight().getValue(), ((in.swiggy.android.commons.utils.contextservice.b) this.f30746g).f31949a);
    }

    public final int U3(ItemStyle itemStyle) {
        return b.b[itemStyle.getWidth().getType().ordinal()] == 1 ? (int) (itemStyle.getWidth().getValue() * ((Number) this.v.getF87262a()).intValue()) : com.google.android.play.core.appupdate.b.Q(itemStyle.getWidth().getValue(), ((in.swiggy.android.commons.utils.contextservice.b) this.f30746g).f31949a);
    }

    public String V3() {
        return "#FF5200";
    }

    public String W3() {
        return "#FF5301";
    }

    public String X3() {
        return "#647082";
    }

    public String Y3() {
        return "#676A6D";
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
