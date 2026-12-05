package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import androidx.compose.foundation.gestures.v;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionItemData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46887a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f46888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.f f46889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f46890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f46891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f46892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f46893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f46894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f46895j;

    /* JADX WARN: Code duplicated, block: B:10:0x0046  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5 A[PHI: r5
  0x00e5: PHI (r5v14 java.lang.Integer) = (r5v2 java.lang.Integer), (r5v16 java.lang.Integer) binds: [B:55:0x00f4, B:49:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0112  */
    public a(DineoutRestaurantCollectionCardData dineoutRestaurantCollectionCardData, int i2, BusinessLine businessLine, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, Function1 function1, Function1 function2, in.swiggy.android.dls.compose.filterchip.c cVar2, v vVar, DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle) {
        float fIntValue;
        String color;
        BackgroundDetailsV2 background;
        Integer numValueOf;
        in.swiggy.android.commons.utils.contextservice.c cVar3;
        h hVarC;
        Integer numValueOf2;
        int iIntValue;
        int iIntValue2;
        Object next;
        boolean z;
        h hVarC2;
        Object dVar;
        int i3;
        Media media;
        Dimension height;
        Padding padding;
        CornerRadius cornerRadius;
        BackgroundDetailsV2 background2;
        dineoutRestaurantCollectionCardData.getClass();
        businessLine.getClass();
        cVar.getClass();
        aVar.getClass();
        this.f46887a = aVar;
        this.b = function2;
        this.f46888c = dineoutRestaurantCollectionCardData.getAnalyticsData();
        this.f46889d = new androidx.camera.camera2.internal.compat.workaround.f();
        DineoutRestaurantCollectionStyle style = dineoutRestaurantCollectionCardData.getStyle();
        ContainerStyleV2 containerStyle = dineoutRestaurantCollectionCardData.getContainerStyle();
        Padding padding2 = j.f46934a;
        if (containerStyle != null) {
            int height2 = containerStyle.getHeight();
            Integer numValueOf3 = height2 <= 0 ? null : Integer.valueOf(height2);
            if (numValueOf3 != null) {
                fIntValue = numValueOf3.intValue();
            } else {
                fIntValue = 376.0f;
            }
        } else {
            fIntValue = 376.0f;
        }
        Float fValueOf = Float.valueOf(fIntValue);
        if (containerStyle == null || (background2 = containerStyle.getBackground()) == null || (color = background2.getBackgroundColor()) == null) {
            color = (containerStyle == null || (background = containerStyle.getBackground()) == null) ? null : background.getColor();
            if (color == null) {
                color = "background_tertiary";
            }
        }
        h hVarB = j.b(style, cVar, fValueOf, color, (containerStyle == null || (cornerRadius = containerStyle.getCornerRadius()) == null) ? new CornerRadius(16.0f, 16.0f, 16.0f, 16.0f) : cornerRadius, j.f46934a);
        if (containerStyle != null) {
            int width = containerStyle.getWidth();
            Integer numValueOf4 = width <= 0 ? null : Integer.valueOf(width);
            if (numValueOf4 != null) {
                numValueOf = Integer.valueOf(com.google.android.play.core.appupdate.b.Q(numValueOf4.intValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a));
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        if (dineoutRestaurantCollectionStyle != null) {
            hVarC = j.c(new DineoutRestaurantCollectionStyle(dineoutRestaurantCollectionStyle.getWidth(), dineoutRestaurantCollectionStyle.getHeight(), null, null, null, 28, null), cVar, null, null, null, 60);
            cVar3 = cVar;
        } else {
            cVar3 = cVar;
            hVarC = null;
        }
        if (hVarC != null) {
            int i4 = hVarC.f46918a;
            numValueOf2 = i4 <= 0 ? null : Integer.valueOf(i4);
            if (numValueOf2 != null) {
                iIntValue = numValueOf2.intValue();
            } else {
                int i5 = hVarB.f46918a;
                numValueOf2 = i5 <= 0 ? null : Integer.valueOf(i5);
                if (numValueOf2 != null) {
                    iIntValue = numValueOf2.intValue();
                } else if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = -1;
                }
            }
        } else {
            int i6 = hVarB.f46918a;
            if (i6 <= 0) {
            }
            if (numValueOf2 != null) {
                iIntValue = numValueOf2.intValue();
            } else if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = -1;
            }
        }
        if (hVarC != null) {
            int i7 = hVarC.b;
            Integer numValueOf5 = i7 <= 0 ? null : Integer.valueOf(i7);
            if (numValueOf5 != null) {
                iIntValue2 = numValueOf5.intValue();
            } else {
                iIntValue2 = hVarB.b;
            }
        } else {
            iIntValue2 = hVarB.b;
        }
        this.f46890e = h.a(hVarB, iIntValue, iIntValue2, 28);
        float itemSpacingDp = dineoutRestaurantCollectionCardData.getItemSpacingDp();
        Float fValueOf2 = Float.valueOf(itemSpacingDp);
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        fValueOf2 = itemSpacingDp <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : fValueOf2;
        this.f46891f = fValueOf2 != null ? kotlin.math.c.b(fValueOf2.floatValue()) : 8;
        float lineSpacingDp = dineoutRestaurantCollectionCardData.getLineSpacingDp();
        Float fValueOf3 = lineSpacingDp <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : Float.valueOf(lineSpacingDp);
        this.f46892g = fValueOf3 != null ? kotlin.math.c.b(fValueOf3.floatValue()) : 20;
        BusinessLine businessLine2 = businessLine;
        this.f46893h = new b(dineoutRestaurantCollectionCardData.getHeader(), businessLine2, cVar3, new DineoutRestaurantCollectionCardViewModel$header$1(1, this, a.class, "onHeaderCtaClick", "onHeaderCtaClick(Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", 0));
        List<DineoutRestaurantCollectionItemData> listResolvedItems = dineoutRestaurantCollectionCardData.resolvedItems();
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        for (Object obj : listResolvedItems) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                a0.p();
                throw null;
            }
            DineoutRestaurantCollectionItemData dineoutRestaurantCollectionItemData = (DineoutRestaurantCollectionItemData) obj;
            int i10 = i2 + i8;
            if (dineoutRestaurantCollectionItemData instanceof DineoutRestaurantCollectionItemData.SmallFlat) {
                DineoutRestaurantCollectionItemData.SmallFlat smallFlat = (DineoutRestaurantCollectionItemData.SmallFlat) dineoutRestaurantCollectionItemData;
                r rVar = new r(smallFlat.getData(), i10, businessLine2, cVar3, this.f46887a, function1);
                h hVarC3 = j.c(smallFlat.getStyle(), cVar, null, null, null, 60);
                int i11 = hVarC3.b;
                Integer numValueOf6 = i11 <= 0 ? null : Integer.valueOf(i11);
                dVar = new e(rVar, h.a(hVarC3, 0, numValueOf6 != null ? numValueOf6.intValue() : rVar.f46994g, 29));
            } else {
                in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3;
                if (dineoutRestaurantCollectionItemData instanceof DineoutRestaurantCollectionItemData.HorizontalSmall) {
                    DineoutRestaurantCollectionItemData.HorizontalSmall horizontalSmall = (DineoutRestaurantCollectionItemData.HorizontalSmall) dineoutRestaurantCollectionItemData;
                    t tVar = (t) vVar.invoke(horizontalSmall.getData(), horizontalSmall.getAnalyticsData(), Integer.valueOf(i10));
                    if (tVar != null) {
                        DineoutRestaurantCollectionStyle style2 = horizontalSmall.getStyle();
                        int i12 = tVar.s;
                        Integer numValueOf7 = i12 <= 0 ? null : Integer.valueOf(i12);
                        int iIntValue3 = numValueOf7 != null ? numValueOf7.intValue() : j.a(122.0f, cVar4);
                        int i13 = tVar.t;
                        Integer numValueOf8 = i13 <= 0 ? null : Integer.valueOf(i13);
                        int iIntValue4 = numValueOf8 != null ? numValueOf8.intValue() : j.a(124.0f, cVar4);
                        Padding padding3 = (style2 == null || (padding = style2.getPadding()) == null) ? new Padding(4.0f, 4.0f, 4.0f, 4.0f) : padding;
                        h hVarC4 = j.c(style2, cVar, null, new CornerRadius(12.0f, 12.0f, 12.0f, 12.0f), padding3, 4);
                        int i14 = hVarC4.b;
                        Integer numValueOf9 = i14 <= 0 ? null : Integer.valueOf(i14);
                        h hVarA = h.a(hVarC4, 0, numValueOf9 != null ? numValueOf9.intValue() : j.a(padding3.getTop(), cVar) + iIntValue4 + j.a(padding3.getBottom(), cVar), 29);
                        CornerRadius cornerRadius2 = tVar.u;
                        dVar = new c(tVar, new l(hVarA, iIntValue3, iIntValue4, cornerRadius2 == null ? new CornerRadius(8.0f, 8.0f, 8.0f, 8.0f) : cornerRadius2, j.a(6.0f, cVar)));
                    } else {
                        dVar = null;
                    }
                } else {
                    if (!(dineoutRestaurantCollectionItemData instanceof DineoutRestaurantCollectionItemData.Large)) {
                        androidx.work.impl.model.p.j();
                        throw null;
                    }
                    DineoutRestaurantCollectionItemData.Large large = (DineoutRestaurantCollectionItemData.Large) dineoutRestaurantCollectionItemData;
                    in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b bVar = (in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b) cVar2.invoke(large.getData(), Integer.valueOf(i10));
                    DineoutRestaurantBigTileData data = large.getData();
                    Iterator<T> it = data.getMediaFiles().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        media = (Media) next;
                        Dimension width2 = media.getWidth();
                        if ((width2 != null && width2.getValue() > f2) || (((height = media.getHeight()) != null && height.getValue() > f2) || media.getCornerRadius() != null)) {
                            break;
                        }
                    } while (media.getPadding() == null);
                    Media image = (Media) next;
                    if (image == null && (image = data.getImage()) == null) {
                        z = true;
                        hVarC2 = null;
                    } else {
                        Dimension width3 = image.getWidth();
                        Dimension height3 = image.getHeight();
                        CornerRadius cornerRadius3 = image.getCornerRadius();
                        z = true;
                        hVarC2 = j.c(new DineoutRestaurantCollectionStyle(width3, height3, null, cornerRadius3 == null ? data.getMediaCardCornerRadius() : cornerRadius3, image.getPadding(), 4, null), cVar, null, null, null, 60);
                    }
                    DineoutRestaurantCollectionStyle style3 = large.getStyle();
                    h hVar = hVarC2;
                    h hVarC5 = j.c(style3, cVar, ((style3 != null ? style3.getHeight() : null) != null || !((hVarC2 == null || hVarC2.b <= 0) ? false : z)) ? false : z ? null : Float.valueOf(284.0f), null, new Padding(f2, f2, f2, f2), 24);
                    if (hVar != null && (i3 = hVar.f46918a) > 0 && hVar.b > 0) {
                        hVarC5 = h.a(hVarC5, i3, -1, 28);
                    }
                    dVar = new d(bVar, hVarC5, hVar);
                }
            }
            if (dVar != null) {
                arrayList.add(dVar);
            }
            businessLine2 = businessLine;
            cVar3 = cVar;
            i8 = i9;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        this.f46894i = arrayList;
        this.f46895j = !arrayList.isEmpty();
    }

    public static final void a(a aVar, CTA cta) {
        if (cta == null) {
            aVar.getClass();
        } else {
            super.onClick();
            ((DineoutRestaurantCollectionViewModel$cards$1$1$2) aVar.b).invoke(cta);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f46887a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f46888c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        androidx.camera.camera2.internal.compat.workaround.f fVar = this.f46889d;
        if (fVar.f1037a) {
            return;
        }
        fVar.f1037a = true;
        super.n();
    }
}
