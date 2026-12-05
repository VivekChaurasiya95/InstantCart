package in.swiggy.android.dodineoutwidgets.models.bookingslots;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutBookingSlotsData;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k {
    public static final void a(i iVar, int i2) {
        Function0 function0;
        iVar.getClass();
        h hVar = iVar.b;
        f fVar = hVar instanceof f ? (f) hVar : null;
        if (fVar != null) {
            ArrayList arrayList = fVar.f46648a;
            if (i2 < 1) {
                i2 = 1;
            }
            List listW0 = CollectionsKt.w0(arrayList, i2);
            if (listW0 != null) {
                Iterator it = listW0.iterator();
                while (it.hasNext()) {
                    Function0 function1 = ((c) it.next()).f46635e;
                    if (function1 != null) {
                        function1.invoke();
                    }
                }
            }
        }
        d dVar = iVar.f46652d;
        if (dVar == null || (function0 = dVar.f46645k) == null) {
            return;
        }
        function0.invoke();
    }

    public static final Float b(Dimension dimension) {
        if (dimension != null) {
            if (dimension.getType() != DimensionType.TYPE_ABSOLUTE || dimension.getValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                dimension = null;
            }
            if (dimension != null) {
                return Float.valueOf(dimension.getValue());
            }
        }
        return null;
    }

    public static final j c(CTA cta, Function1 function1) {
        if (cta == null) {
            return null;
        }
        String link = cta.getLink();
        if (link == null || StringsKt.T(link)) {
            cta = null;
        }
        if (cta == null || function1 == null) {
            return null;
        }
        return new j(function1, cta, 1);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final i d(DineoutBookingSlotsData dineoutBookingSlotsData, Function1 function1, Function1 function2) {
        h gVar;
        CtaMetaInfo meta;
        Padding padding;
        b bVarE;
        c cVar;
        DineoutBookingSlotsData.State state = dineoutBookingSlotsData.getState();
        d dVar = null;
        if (state instanceof DineoutBookingSlotsData.State.Available) {
            List<DineoutBookingSlotsData.Slot> slots = ((DineoutBookingSlotsData.State.Available) state).getSlots();
            ArrayList arrayList = new ArrayList();
            for (DineoutBookingSlotsData.Slot slot : slots) {
                b bVarE2 = e(slot.getTitle());
                if (bVarE2 == null) {
                    cVar = null;
                } else {
                    String id = slot.getId();
                    TextInfoV2 subTitle = slot.getSubTitle();
                    b bVarE3 = subTitle != null ? e(subTitle) : null;
                    j jVarC = c(slot.getCta(), function1);
                    CTA cta = slot.getCta();
                    cVar = new c(id, bVarE2, bVarE3, jVarC, (cta == null || function2 == null) ? null : new j(function2, cta, 0));
                }
                if (cVar != null) {
                    arrayList.add(cVar);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                gVar = new f(arrayList);
            } else {
                gVar = null;
            }
        } else {
            if (!(state instanceof DineoutBookingSlotsData.State.Empty)) {
                p.j();
                return null;
            }
            DineoutBookingSlotsData.State.Empty empty = (DineoutBookingSlotsData.State.Empty) state;
            TextInfoV2 title = empty.getTitle();
            b bVarE4 = title != null ? e(title) : null;
            TextInfoV2 subTitle2 = empty.getSubTitle();
            b bVarE5 = subTitle2 != null ? e(subTitle2) : null;
            if (bVarE4 == null && bVarE5 == null) {
                gVar = null;
            } else {
                gVar = new g(bVarE4, bVarE5);
            }
        }
        if (gVar == null) {
            return null;
        }
        DineoutBookingSlotsData.Header header = dineoutBookingSlotsData.getHeader();
        e eVar = (header == null || (bVarE = e(header.getText())) == null) ? null : new e(bVarE, header.getShowSeparator(), header.getPadding());
        DineoutBookingSlotsData.Style style = dineoutBookingSlotsData.getStyle();
        a aVar = style != null ? new a(b(style.getWidth()), b(style.getHeight()), style.getBackgroundColor(), style.getPadding(), style.getCornerRadius(), style.getItemSpacing()) : null;
        DineoutBookingSlotsData.MoreCTA cta2 = dineoutBookingSlotsData.getCta();
        if (cta2 != null && (meta = cta2.getAction().getMeta()) != null) {
            DineoutBookingSlotsData.MoreCTA.IconStyle iconStyle = cta2.getIconStyle();
            boolean showIcon = iconStyle != null ? iconStyle.getShowIcon() : true;
            Float fB = b(cta2.getWidth());
            Float fB2 = b(meta.getHeight());
            Float fB3 = b(iconStyle != null ? iconStyle.getWidth() : null);
            Float fB4 = b(iconStyle != null ? iconStyle.getHeight() : null);
            String color = iconStyle != null ? iconStyle.getColor() : null;
            String str = color == null ? "" : color;
            String ctaBgColor = meta.getCtaBgColor();
            String str2 = ctaBgColor == null ? "" : ctaBgColor;
            PaddingInfo paddingInfo = meta.getPaddingInfo();
            if (paddingInfo != null) {
                Float start = paddingInfo.getStart();
                float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float fFloatValue2 = start != null ? start.floatValue() : 0.0f;
                Float top = paddingInfo.getTop();
                float fFloatValue3 = top != null ? top.floatValue() : 0.0f;
                Float end = paddingInfo.getEnd();
                float fFloatValue4 = end != null ? end.floatValue() : 0.0f;
                Float bottom = paddingInfo.getBottom();
                if (bottom != null) {
                    fFloatValue = bottom.floatValue();
                }
                padding = new Padding(fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue);
            } else {
                dVar = null;
                padding = null;
            }
            CornerRadius cornerRadius = meta.getCornerRadius();
            j jVarC2 = c(cta2.getAction(), function1);
            CTA action = cta2.getAction();
            dVar = new d(showIcon, fB, fB2, fB3, fB4, str, str2, padding, cornerRadius, jVarC2, (action == null || function2 == null) ? dVar : new j(function2, action, 0));
        }
        return new i(eVar, gVar, aVar, dVar);
    }

    public static final b e(TextInfoV2 textInfoV2) {
        String title = textInfoV2.getTitle();
        String str = null;
        if (title != null) {
            if (StringsKt.T(title)) {
                title = null;
            }
            if (title != null) {
                boolean zE = Intrinsics.e(textInfoV2.getStrikeThrough(), Boolean.TRUE);
                String backgroundColor = textInfoV2.getBackgroundColor();
                if (backgroundColor != null && !StringsKt.T(backgroundColor)) {
                    str = backgroundColor;
                }
                return new b(textInfoV2, zE, str);
            }
        }
        return null;
    }
}
