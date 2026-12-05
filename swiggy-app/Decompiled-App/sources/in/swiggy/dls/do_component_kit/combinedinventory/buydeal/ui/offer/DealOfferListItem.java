package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.text.Html;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import com.google.android.exoplayer2.ui.a0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.o;
import in.swiggy.dls.common_component_kit.model.v;
import in.swiggy.dls.componentkit.menuitem.d0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.f;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.c;
import in.swiggy.dls.do_component_kit.databinding.m;
import in.swiggy.dls.do_component_kit.g;
import in.swiggy.dls.do_component_kit.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001a¨\u0006\u001f"}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/offer/DealOfferListItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/cardcontainer/a;", "getCardContainerDataModel", "()Lin/swiggy/android/dls/cardcontainer/a;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/d;", "header", "", "setHeaderData", "(Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/d;)V", "Lin/swiggy/android/dls/imageloading/e;", "imageData", "setOneImage", "(Lin/swiggy/android/dls/imageloading/e;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/c;", "model", "setDataModel", "(Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/c;)V", "value", "a", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/c;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealOfferListItem extends ConstraintLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f82641d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public c model;
    public final m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f82643c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DealOfferListItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (m) h.d(LayoutInflater.from(context), g.dls_ck_deal_offer_list_item, this, true, null);
    }

    private final in.swiggy.android.dls.cardcontainer.a getCardContainerDataModel() {
        p pVar;
        CardThemeColor cardThemeColor;
        f fVar;
        Float f2;
        k kVar = new k(CardThemeColor.COLOR_BORDER_SECONDARY);
        CardThemeColor cardThemeColor2 = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
        c cVar = this.model;
        float fFloatValue = 1.0f;
        if (cVar == null || (fVar = cVar.f82578e) == null) {
            pVar = kVar;
            cardThemeColor = cardThemeColor2;
        } else {
            d dVar = fVar.b;
            d dVar2 = fVar.f82556a;
            p pVar2 = l() ? dVar2.f82543a : dVar.f82543a;
            CardThemeColor cardThemeColor3 = l() ? dVar2.b : dVar.b;
            if (!l() ? (f2 = dVar.f82549h) != null : (f2 = dVar2.f82549h) != null) {
                fFloatValue = f2.floatValue();
            }
            pVar = pVar2;
            cardThemeColor = cardThemeColor3;
        }
        return new in.swiggy.android.dls.cardcontainer.a(pVar, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp), new in.swiggy.android.dls.cardcontainer.g(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_0dp), cardThemeColor, fFloatValue, false, 32);
    }

    private final void setHeaderData(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.d header) {
        m mVar = this.b;
        DlsTextView dlsTextView = mVar.y;
        AppCompatImageView appCompatImageView = mVar.A;
        dlsTextView.setText(header.f82579a);
        mVar.y.setTextColor(header.b);
        e eVar = header.f82580c;
        if (eVar == null) {
            this.f82643c = null;
            appCompatImageView.getClass();
            in.swiggy.android.nux.fragments.b.P(appCompatImageView, false);
            return;
        }
        String str = eVar.f45173a;
        appCompatImageView.getClass();
        in.swiggy.android.nux.fragments.b.n0(appCompatImageView, false);
        if (Intrinsics.e(str, this.f82643c)) {
            return;
        }
        this.f82643c = str;
        setOneImage(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024d  */
    /* JADX WARN: Code duplicated, block: B:101:0x024f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0282  */
    /* JADX WARN: Code duplicated, block: B:118:0x0292  */
    /* JADX WARN: Code duplicated, block: B:120:0x029b  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:135:0x031b  */
    /* JADX WARN: Code duplicated, block: B:140:0x032b  */
    /* JADX WARN: Code duplicated, block: B:144:0x0341  */
    /* JADX WARN: Code duplicated, block: B:146:0x034d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0350  */
    /* JADX WARN: Code duplicated, block: B:149:0x0353  */
    /* JADX WARN: Code duplicated, block: B:150:0x0356  */
    /* JADX WARN: Code duplicated, block: B:152:0x0359  */
    /* JADX WARN: Code duplicated, block: B:153:0x035b  */
    /* JADX WARN: Code duplicated, block: B:156:0x036d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0379  */
    /* JADX WARN: Code duplicated, block: B:159:0x037c  */
    /* JADX WARN: Code duplicated, block: B:161:0x037f  */
    /* JADX WARN: Code duplicated, block: B:162:0x0382  */
    /* JADX WARN: Code duplicated, block: B:164:0x0385  */
    /* JADX WARN: Code duplicated, block: B:165:0x0387  */
    /* JADX WARN: Code duplicated, block: B:170:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:171:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:174:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:177:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:178:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:182:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:237:0x041e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x01af  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x020d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0223 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0225  */
    /* JADX WARN: Code duplicated, block: B:94:0x023b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0247  */
    /* JADX WARN: Code duplicated, block: B:98:0x024a  */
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
    private final void setModel(c cVar) {
        Object next;
        DlsTextView dlsTextView;
        Spanned spannedFromHtml;
        String str;
        String str2;
        TextColor textColor;
        boolean z;
        int i2;
        int i3;
        int iF;
        String string;
        String str3;
        Spanned spannedFromHtml2;
        String str4;
        boolean z2;
        c cVar2;
        CardThemeColor cardThemeColor;
        in.swiggy.dls.common_component_kit.model.e eVar;
        final String str5;
        boolean z3;
        DlsTextView dlsTextView2;
        String str6;
        String str7;
        Spanned spannedFromHtml3;
        String string2;
        boolean zP;
        NormalButton normalButton;
        String str8;
        String str9;
        Spanned spannedFromHtml4;
        f fVar;
        TextColor textColor2;
        this.model = cVar;
        if (cVar != null) {
            m mVar = this.b;
            CardContainer cardContainer = mVar.B;
            LinearLayout linearLayout = mVar.w;
            View view = mVar.C;
            LinearLayout linearLayout2 = mVar.z;
            DlsTextView dlsTextView3 = mVar.x;
            cardContainer.setDataModel(getCardContainerDataModel());
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp);
            int paddingLeft = cardContainer.getPaddingLeft();
            int paddingRight = cardContainer.getPaddingRight();
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.b bVar = cVar.f82577d;
            List list = cVar.f82576c;
            ViewGroup viewGroup = null;
            String str10 = bVar != null ? bVar.f82572a : null;
            boolean z4 = false;
            cardContainer.setPadding(paddingLeft, dimensionPixelSize, paddingRight, (str10 == null || str10.length() == 0) ? dimensionPixelSize : 0);
            ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar2 = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar2).topMargin = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_0dp);
            ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_0dp);
            cardContainer.setLayoutParams(eVar2);
            linearLayout2.getClass();
            ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                return;
            }
            androidx.constraintlayout.widget.e eVar3 = (androidx.constraintlayout.widget.e) layoutParams2;
            ((ViewGroup.MarginLayoutParams) eVar3).topMargin = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp);
            linearLayout2.setLayoutParams(eVar3);
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((in.swiggy.dls.common_component_kit.model.e) next).o);
            if (next != null) {
                setHeaderData(cVar.f82575a);
            } else {
                setHeaderData(cVar.b);
            }
            Context context = cardContainer.getContext();
            linearLayout2.removeAllViews();
            ListIterator listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                final in.swiggy.dls.common_component_kit.model.e eVar4 = (in.swiggy.dls.common_component_kit.model.e) listIterator.next();
                final int iNextIndex = listIterator.nextIndex();
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                int i4 = in.swiggy.dls.do_component_kit.databinding.k.F;
                DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
                in.swiggy.dls.do_component_kit.databinding.k kVar = (in.swiggy.dls.do_component_kit.databinding.k) z.s(layoutInflaterFrom, g.dls_ck_deal_offer_desc_item, viewGroup, z4, viewGroup);
                kVar.getClass();
                String str11 = eVar4.f79623a;
                String str12 = eVar4.f79626e;
                TextColor textColor3 = eVar4.f79625d;
                ListIterator listIterator2 = listIterator;
                String str13 = eVar4.f79624c;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h hVar = cVar3 != null ? (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h) cVar3.f82536g.get(str11) : null;
                DlsTextView dlsTextView4 = dlsTextView3;
                DlsTextView dlsTextView5 = kVar.A;
                LinearLayout linearLayout3 = linearLayout;
                NormalButton normalButton2 = kVar.D;
                View view2 = view;
                ConstraintLayout constraintLayout = kVar.y;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.b bVar2 = bVar;
                RadioButton radioButton = kVar.z;
                LinearLayout linearLayout4 = linearLayout2;
                View view3 = kVar.x;
                DlsTextView dlsTextView6 = kVar.w;
                DlsTextView dlsTextView7 = kVar.C;
                DlsTextView dlsTextView8 = kVar.E;
                m mVar2 = mVar;
                DlsTextView dlsTextView9 = kVar.B;
                dlsTextView5.setText(hVar != null ? hVar.f82560c : null);
                dlsTextView7.getClass();
                in.swiggy.android.nux.fragments.b.P(dlsTextView7, false);
                String str14 = hVar != null ? hVar.f82565h : null;
                if (str14 != null && !StringsKt.T(str14)) {
                    dlsTextView7.setText(str14);
                    if (hVar != null && (textColor2 = hVar.f82566i) != null) {
                        dlsTextView7.setTextColor(textColor2);
                    }
                    in.swiggy.android.nux.fragments.b.n0(dlsTextView7, false);
                }
                if (eVar4.p) {
                    dlsTextView9.getClass();
                    in.swiggy.android.nux.fragments.b.n0(dlsTextView9, false);
                } else {
                    dlsTextView9.getClass();
                    in.swiggy.android.nux.fragments.b.P(dlsTextView9, false);
                }
                final int iD = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.d(str11);
                boolean z5 = (iD > 0 || str13 == null || StringsKt.T(str13)) ? false : true;
                if (z5) {
                    dlsTextView9.setText(str13);
                    dlsTextView9.setTextColor(textColor3);
                } else {
                    if (str12 == null || StringsKt.T(str12)) {
                        dlsTextView9.getClass();
                        z = false;
                        in.swiggy.android.nux.fragments.b.P(dlsTextView9, false);
                    } else {
                        dlsTextView9.setText(context != null ? context.getString(j.dls_ck_adjoining_subtext, Integer.valueOf(iD), str12) : null);
                        dlsTextView9.setTextColor(eVar4.f79627f);
                    }
                    if (eVar4.o) {
                        dlsTextView5.setTextColor(eVar4.b);
                        dlsTextView6.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                    } else {
                        dlsTextView9.getClass();
                        in.swiggy.android.nux.fragments.b.n0(dlsTextView9, z);
                        TextColor textColor4 = TextColor.TEXT_COLOR_DISABLED;
                        dlsTextView5.setTextColor(textColor4);
                        dlsTextView6.setTextColor(textColor4);
                        dlsTextView7.setTextColor(textColor4);
                        if (z5) {
                            dlsTextView9.setTextColor(textColor3);
                        } else {
                            i2 = eVar4.f79634m;
                            i3 = eVar4.n;
                            iF = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                            if (iF > iD) {
                                string = getContext().getString(j.dls_ck_guest_selected_greater_than_inventory_count, Integer.valueOf(iD));
                                string.getClass();
                            } else if (iF > i3) {
                                string = getContext().getString(j.dls_ck_guest_selected_greater_than_max_cap, Integer.valueOf(i3));
                                string.getClass();
                            } else if (iF < i2) {
                                string = getContext().getString(j.dls_ck_guest_selected_less_than_min_cap, Integer.valueOf(i2));
                                string.getClass();
                            } else if (i3 > iD) {
                                string = getContext().getString(j.dls_ck_max_cap_greater_than_inventory_count, Integer.valueOf(iD));
                                string.getClass();
                            } else {
                                string = "";
                            }
                            dlsTextView9.setText(string);
                            dlsTextView9.setTextColor(TextColor.COLOR_NEGATIVE);
                        }
                    }
                    if (hVar != null) {
                        str3 = hVar.f82564g;
                    } else {
                        str3 = null;
                    }
                    if (str3 == null) {
                        spannedFromHtml2 = null;
                    } else {
                        try {
                            spannedFromHtml2 = Html.fromHtml(str3, 0);
                        } catch (Exception unused) {
                            spannedFromHtml2 = null;
                        }
                    }
                    dlsTextView6.setText(spannedFromHtml2);
                    v vVar = eVar4.f79629h;
                    str4 = vVar.f79719a;
                    if (str4 != null || str4.length() == 0) {
                        dlsTextView8.getClass();
                        z2 = false;
                        in.swiggy.android.nux.fragments.b.P(dlsTextView8, false);
                    } else {
                        dlsTextView8.setText(str4);
                        in.swiggy.android.nux.fragments.b.n0(dlsTextView8, false);
                        String str15 = vVar.f79720c;
                        if (str15 != null && str15.length() != 0) {
                            dlsTextView8.setOnClickListener(new d0(10, vVar, str15));
                        }
                        z2 = false;
                    }
                    dlsTextView9.getClass();
                    if (dlsTextView9.getVisibility() == 0) {
                        dlsTextView8.getClass();
                        if (dlsTextView8.getVisibility() == 0) {
                            view3.getClass();
                            in.swiggy.android.nux.fragments.b.n0(view3, z2);
                        } else {
                            view3.getClass();
                            in.swiggy.android.nux.fragments.b.P(view3, z2);
                        }
                    } else {
                        view3.getClass();
                        in.swiggy.android.nux.fragments.b.P(view3, z2);
                    }
                    radioButton.getClass();
                    cVar2 = this.model;
                    if (cVar2 != null || (fVar = cVar2.f82578e) == null) {
                        cardThemeColor = CardThemeColor.COLOR_PRIMARY;
                    } else {
                        cardThemeColor = (l() ? fVar.f82556a : fVar.b).f82548g;
                        if (cardThemeColor == null) {
                            cardThemeColor = CardThemeColor.COLOR_PRIMARY;
                        }
                    }
                    Resources.Theme theme = getContext().getTheme();
                    theme.getClass();
                    int color = getContext().getColor(kotlin.jvm.internal.m.O(theme, cardThemeColor.getColorAttr()));
                    Context context2 = getContext();
                    Resources.Theme theme2 = getContext().getTheme();
                    theme2.getClass();
                    radioButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{color, context2.getColor(kotlin.jvm.internal.m.O(theme2, in.swiggy.android.dls.f.textColorLowEmphasis))}));
                    eVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82587d;
                    if (eVar != null) {
                        str5 = str11;
                        if (!Intrinsics.e(eVar.f79623a, str5) && eVar4.o) {
                            z3 = true;
                        }
                        radioButton.setChecked(z3);
                        dlsTextView2 = mVar2.y;
                        if (Intrinsics.e(dlsTextView2.getText(), "EXCLUSIVE")) {
                            Resources resources = getResources();
                            int i5 = j.dls_ck_combined_inv_selected_one_offer;
                            CharSequence text = dlsTextView2.getText();
                            if (hVar != null) {
                                str8 = hVar.f82560c;
                            } else {
                                str8 = null;
                            }
                            if (hVar != null) {
                                str9 = hVar.f82564g;
                            } else {
                                str9 = null;
                            }
                            if (str9 == null) {
                                spannedFromHtml4 = null;
                            } else {
                                try {
                                    spannedFromHtml4 = Html.fromHtml(str9, 0);
                                } catch (Exception unused2) {
                                    spannedFromHtml4 = null;
                                }
                            }
                            string2 = resources.getString(i5, text, str8, spannedFromHtml4, Integer.valueOf(iD));
                        } else {
                            Resources resources2 = getResources();
                            int i6 = j.dls_ck_combined_inv_selected_reg_offer;
                            CharSequence text2 = dlsTextView2.getText();
                            if (hVar != null) {
                                str6 = hVar.f82560c;
                            } else {
                                str6 = null;
                            }
                            if (hVar != null) {
                                str7 = hVar.f82564g;
                            } else {
                                str7 = null;
                            }
                            if (str7 == null) {
                                spannedFromHtml3 = null;
                            } else {
                                try {
                                    spannedFromHtml3 = Html.fromHtml(str7, 0);
                                } catch (Exception unused3) {
                                    spannedFromHtml3 = null;
                                }
                            }
                            string2 = resources2.getString(i6, text2, str6, spannedFromHtml3, Integer.valueOf(iD));
                        }
                        string2.getClass();
                        Context context3 = getContext();
                        context3.getClass();
                        zP = in.swiggy.android.widget.instamart.grid.di.a.p(context3);
                        constraintLayout.setClickable(true);
                        if (zP) {
                            constraintLayout.setFocusable(true);
                            constraintLayout.setFocusableInTouchMode(true);
                        } else {
                            constraintLayout.setFocusable(false);
                            constraintLayout.setFocusableInTouchMode(false);
                        }
                        x0.o(constraintLayout, new b(string2, z3, this));
                        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.a
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                in.swiggy.dls.common_component_kit.model.e eVar5 = eVar4;
                                String str16 = eVar5.f79624c;
                                int i7 = DealOfferListItem.f82641d;
                                boolean z6 = eVar5.o;
                                o oVar = eVar5.f79630i;
                                int i8 = eVar5.n;
                                int i9 = eVar5.f79634m;
                                String str17 = str5;
                                int i10 = iNextIndex;
                                if (z6) {
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                                    int iF2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                                    if (iF2 < i9) {
                                        String quantityString = view4.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_min_cover_msg, i9, Integer.valueOf(i9));
                                        quantityString.getClass();
                                        in.swiggy.dls.componentkit.snackbar.helpers.c.v(view4, quantityString);
                                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF2, i10, quantityString);
                                        return;
                                    }
                                    if (iF2 > i8) {
                                        String quantityString2 = view4.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_max_cover_msg, i9, Integer.valueOf(i8));
                                        quantityString2.getClass();
                                        in.swiggy.dls.componentkit.snackbar.helpers.c.v(view4, quantityString2);
                                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF2, i10, quantityString2);
                                        return;
                                    }
                                    if (!StringsKt.T(oVar.f79676a)) {
                                        oVar.f79677c.invoke(oVar, eVar5);
                                        return;
                                    } else {
                                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.j(eVar5, Integer.valueOf(i10));
                                        return;
                                    }
                                }
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                                int iF3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                                int i11 = iD;
                                if (i11 > 0 && iF3 < i9) {
                                    String quantityString3 = view4.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_min_cover_msg, i9, Integer.valueOf(i9));
                                    quantityString3.getClass();
                                    in.swiggy.dls.componentkit.snackbar.helpers.c.v(view4, quantityString3);
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF3, i10, quantityString3);
                                    return;
                                }
                                if (i11 > 0) {
                                    String quantityString4 = view4.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_less_covers_msg, i11, Integer.valueOf(i11));
                                    quantityString4.getClass();
                                    in.swiggy.dls.componentkit.snackbar.helpers.c.v(view4, quantityString4);
                                } else {
                                    String string3 = view4.getContext().getResources().getString(j.dls_ck_buy_deal_no_inventory_msg);
                                    string3.getClass();
                                    in.swiggy.dls.componentkit.snackbar.helpers.c.v(view4, string3);
                                }
                            }
                        });
                        if (context != null && in.swiggy.android.widget.instamart.grid.di.a.p(context)) {
                            if (z3) {
                                normalButton = normalButton2;
                                normalButton.setVisibility(0);
                            } else {
                                normalButton = normalButton2;
                                normalButton.setVisibility(8);
                            }
                            normalButton.setOnClickListener(new a0(7));
                        }
                        linearLayout4.addView(kVar.f10142e);
                        if (listIterator2.hasNext()) {
                            View view4 = new View(getContext());
                            view4.setLayoutParams(new LinearLayout.LayoutParams(-2, view4.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp)));
                            linearLayout4.addView(view4);
                        }
                        linearLayout2 = linearLayout4;
                        mVar = mVar2;
                        listIterator = listIterator2;
                        dlsTextView3 = dlsTextView4;
                        linearLayout = linearLayout3;
                        view = view2;
                        bVar = bVar2;
                        viewGroup = null;
                        z4 = false;
                    } else {
                        str5 = str11;
                    }
                    z3 = false;
                    radioButton.setChecked(z3);
                    dlsTextView2 = mVar2.y;
                    if (Intrinsics.e(dlsTextView2.getText(), "EXCLUSIVE")) {
                        Resources resources3 = getResources();
                        int i7 = j.dls_ck_combined_inv_selected_one_offer;
                        CharSequence text3 = dlsTextView2.getText();
                        if (hVar != null) {
                            str8 = hVar.f82560c;
                        } else {
                            str8 = null;
                        }
                        if (hVar != null) {
                            str9 = hVar.f82564g;
                        } else {
                            str9 = null;
                        }
                        if (str9 == null) {
                            spannedFromHtml4 = null;
                        } else {
                            spannedFromHtml4 = Html.fromHtml(str9, 0);
                        }
                        string2 = resources3.getString(i7, text3, str8, spannedFromHtml4, Integer.valueOf(iD));
                    } else {
                        Resources resources4 = getResources();
                        int i8 = j.dls_ck_combined_inv_selected_reg_offer;
                        CharSequence text4 = dlsTextView2.getText();
                        if (hVar != null) {
                            str6 = hVar.f82560c;
                        } else {
                            str6 = null;
                        }
                        if (hVar != null) {
                            str7 = hVar.f82564g;
                        } else {
                            str7 = null;
                        }
                        if (str7 == null) {
                            spannedFromHtml3 = null;
                        } else {
                            spannedFromHtml3 = Html.fromHtml(str7, 0);
                        }
                        string2 = resources4.getString(i8, text4, str6, spannedFromHtml3, Integer.valueOf(iD));
                    }
                    string2.getClass();
                    Context context4 = getContext();
                    context4.getClass();
                    zP = in.swiggy.android.widget.instamart.grid.di.a.p(context4);
                    constraintLayout.setClickable(true);
                    if (zP) {
                        constraintLayout.setFocusable(true);
                        constraintLayout.setFocusableInTouchMode(true);
                    } else {
                        constraintLayout.setFocusable(false);
                        constraintLayout.setFocusableInTouchMode(false);
                    }
                    x0.o(constraintLayout, new b(string2, z3, this));
                    constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            in.swiggy.dls.common_component_kit.model.e eVar5 = eVar4;
                            String str16 = eVar5.f79624c;
                            int i9 = DealOfferListItem.f82641d;
                            boolean z6 = eVar5.o;
                            o oVar = eVar5.f79630i;
                            int i10 = eVar5.n;
                            int i11 = eVar5.f79634m;
                            String str17 = str5;
                            int i12 = iNextIndex;
                            if (z6) {
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                                int iF2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                                if (iF2 < i11) {
                                    String quantityString = view5.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_min_cover_msg, i11, Integer.valueOf(i11));
                                    quantityString.getClass();
                                    in.swiggy.dls.componentkit.snackbar.helpers.c.v(view5, quantityString);
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF2, i12, quantityString);
                                    return;
                                }
                                if (iF2 > i10) {
                                    String quantityString2 = view5.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_max_cover_msg, i11, Integer.valueOf(i10));
                                    quantityString2.getClass();
                                    in.swiggy.dls.componentkit.snackbar.helpers.c.v(view5, quantityString2);
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF2, i12, quantityString2);
                                    return;
                                }
                                if (!StringsKt.T(oVar.f79676a)) {
                                    oVar.f79677c.invoke(oVar, eVar5);
                                    return;
                                } else {
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.j(eVar5, Integer.valueOf(i12));
                                    return;
                                }
                            }
                            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                            int iF3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                            int i13 = iD;
                            if (i13 > 0 && iF3 < i11) {
                                String quantityString3 = view5.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_min_cover_msg, i11, Integer.valueOf(i11));
                                quantityString3.getClass();
                                in.swiggy.dls.componentkit.snackbar.helpers.c.v(view5, quantityString3);
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF3, i12, quantityString3);
                                return;
                            }
                            if (i13 > 0) {
                                String quantityString4 = view5.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_less_covers_msg, i13, Integer.valueOf(i13));
                                quantityString4.getClass();
                                in.swiggy.dls.componentkit.snackbar.helpers.c.v(view5, quantityString4);
                            } else {
                                String string3 = view5.getContext().getResources().getString(j.dls_ck_buy_deal_no_inventory_msg);
                                string3.getClass();
                                in.swiggy.dls.componentkit.snackbar.helpers.c.v(view5, string3);
                            }
                        }
                    });
                    if (context != null) {
                        if (z3) {
                            normalButton = normalButton2;
                            normalButton.setVisibility(0);
                        } else {
                            normalButton = normalButton2;
                            normalButton.setVisibility(8);
                        }
                        normalButton.setOnClickListener(new a0(7));
                    }
                    linearLayout4.addView(kVar.f10142e);
                    if (listIterator2.hasNext()) {
                        View view5 = new View(getContext());
                        view5.setLayoutParams(new LinearLayout.LayoutParams(-2, view5.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp)));
                        linearLayout4.addView(view5);
                    }
                    linearLayout2 = linearLayout4;
                    mVar = mVar2;
                    listIterator = listIterator2;
                    dlsTextView3 = dlsTextView4;
                    linearLayout = linearLayout3;
                    view = view2;
                    bVar = bVar2;
                    viewGroup = null;
                    z4 = false;
                }
                z = false;
                if (eVar4.o) {
                    dlsTextView5.setTextColor(eVar4.b);
                    dlsTextView6.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                } else {
                    dlsTextView9.getClass();
                    in.swiggy.android.nux.fragments.b.n0(dlsTextView9, z);
                    TextColor textColor5 = TextColor.TEXT_COLOR_DISABLED;
                    dlsTextView5.setTextColor(textColor5);
                    dlsTextView6.setTextColor(textColor5);
                    dlsTextView7.setTextColor(textColor5);
                    if (z5) {
                        dlsTextView9.setTextColor(textColor3);
                    } else {
                        i2 = eVar4.f79634m;
                        i3 = eVar4.n;
                        iF = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                        if (iF > iD) {
                            string = getContext().getString(j.dls_ck_guest_selected_greater_than_inventory_count, Integer.valueOf(iD));
                            string.getClass();
                        } else if (iF > i3) {
                            string = getContext().getString(j.dls_ck_guest_selected_greater_than_max_cap, Integer.valueOf(i3));
                            string.getClass();
                        } else if (iF < i2) {
                            string = getContext().getString(j.dls_ck_guest_selected_less_than_min_cap, Integer.valueOf(i2));
                            string.getClass();
                        } else if (i3 > iD) {
                            string = getContext().getString(j.dls_ck_max_cap_greater_than_inventory_count, Integer.valueOf(iD));
                            string.getClass();
                        } else {
                            string = "";
                        }
                        dlsTextView9.setText(string);
                        dlsTextView9.setTextColor(TextColor.COLOR_NEGATIVE);
                    }
                }
                if (hVar != null) {
                    str3 = hVar.f82564g;
                } else {
                    str3 = null;
                }
                if (str3 == null) {
                    spannedFromHtml2 = null;
                } else {
                    spannedFromHtml2 = Html.fromHtml(str3, 0);
                }
                dlsTextView6.setText(spannedFromHtml2);
                v vVar2 = eVar4.f79629h;
                str4 = vVar2.f79719a;
                if (str4 != null) {
                    dlsTextView8.getClass();
                    z2 = false;
                    in.swiggy.android.nux.fragments.b.P(dlsTextView8, false);
                } else {
                    dlsTextView8.getClass();
                    z2 = false;
                    in.swiggy.android.nux.fragments.b.P(dlsTextView8, false);
                }
                dlsTextView9.getClass();
                if (dlsTextView9.getVisibility() == 0) {
                    dlsTextView8.getClass();
                    if (dlsTextView8.getVisibility() == 0) {
                        view3.getClass();
                        in.swiggy.android.nux.fragments.b.n0(view3, z2);
                    } else {
                        view3.getClass();
                        in.swiggy.android.nux.fragments.b.P(view3, z2);
                    }
                } else {
                    view3.getClass();
                    in.swiggy.android.nux.fragments.b.P(view3, z2);
                }
                radioButton.getClass();
                cVar2 = this.model;
                if (cVar2 != null) {
                    cardThemeColor = CardThemeColor.COLOR_PRIMARY;
                } else {
                    cardThemeColor = CardThemeColor.COLOR_PRIMARY;
                }
                Resources.Theme theme3 = getContext().getTheme();
                theme3.getClass();
                int color2 = getContext().getColor(kotlin.jvm.internal.m.O(theme3, cardThemeColor.getColorAttr()));
                Context context5 = getContext();
                Resources.Theme theme4 = getContext().getTheme();
                theme4.getClass();
                radioButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{color2, context5.getColor(kotlin.jvm.internal.m.O(theme4, in.swiggy.android.dls.f.textColorLowEmphasis))}));
                eVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82587d;
                if (eVar != null) {
                    str5 = str11;
                    if (!Intrinsics.e(eVar.f79623a, str5)) {
                    }
                    radioButton.setChecked(z3);
                    dlsTextView2 = mVar2.y;
                    if (Intrinsics.e(dlsTextView2.getText(), "EXCLUSIVE")) {
                        Resources resources5 = getResources();
                        int i9 = j.dls_ck_combined_inv_selected_one_offer;
                        CharSequence text5 = dlsTextView2.getText();
                        if (hVar != null) {
                            str8 = hVar.f82560c;
                        } else {
                            str8 = null;
                        }
                        if (hVar != null) {
                            str9 = hVar.f82564g;
                        } else {
                            str9 = null;
                        }
                        if (str9 == null) {
                            spannedFromHtml4 = null;
                        } else {
                            spannedFromHtml4 = Html.fromHtml(str9, 0);
                        }
                        string2 = resources5.getString(i9, text5, str8, spannedFromHtml4, Integer.valueOf(iD));
                    } else {
                        Resources resources6 = getResources();
                        int i10 = j.dls_ck_combined_inv_selected_reg_offer;
                        CharSequence text6 = dlsTextView2.getText();
                        if (hVar != null) {
                            str6 = hVar.f82560c;
                        } else {
                            str6 = null;
                        }
                        if (hVar != null) {
                            str7 = hVar.f82564g;
                        } else {
                            str7 = null;
                        }
                        if (str7 == null) {
                            spannedFromHtml3 = null;
                        } else {
                            spannedFromHtml3 = Html.fromHtml(str7, 0);
                        }
                        string2 = resources6.getString(i10, text6, str6, spannedFromHtml3, Integer.valueOf(iD));
                    }
                    string2.getClass();
                    Context context6 = getContext();
                    context6.getClass();
                    zP = in.swiggy.android.widget.instamart.grid.di.a.p(context6);
                    constraintLayout.setClickable(true);
                    if (zP) {
                        constraintLayout.setFocusable(true);
                        constraintLayout.setFocusableInTouchMode(true);
                    } else {
                        constraintLayout.setFocusable(false);
                        constraintLayout.setFocusableInTouchMode(false);
                    }
                    x0.o(constraintLayout, new b(string2, z3, this));
                    constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view6) {
                            in.swiggy.dls.common_component_kit.model.e eVar5 = eVar4;
                            String str16 = eVar5.f79624c;
                            int i11 = DealOfferListItem.f82641d;
                            boolean z6 = eVar5.o;
                            o oVar = eVar5.f79630i;
                            int i12 = eVar5.n;
                            int i13 = eVar5.f79634m;
                            String str17 = str5;
                            int i14 = iNextIndex;
                            if (z6) {
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                                int iF2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                                if (iF2 < i13) {
                                    String quantityString = view6.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_min_cover_msg, i13, Integer.valueOf(i13));
                                    quantityString.getClass();
                                    in.swiggy.dls.componentkit.snackbar.helpers.c.v(view6, quantityString);
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF2, i14, quantityString);
                                    return;
                                }
                                if (iF2 > i12) {
                                    String quantityString2 = view6.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_max_cover_msg, i13, Integer.valueOf(i12));
                                    quantityString2.getClass();
                                    in.swiggy.dls.componentkit.snackbar.helpers.c.v(view6, quantityString2);
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF2, i14, quantityString2);
                                    return;
                                }
                                if (!StringsKt.T(oVar.f79676a)) {
                                    oVar.f79677c.invoke(oVar, eVar5);
                                    return;
                                } else {
                                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.j(eVar5, Integer.valueOf(i14));
                                    return;
                                }
                            }
                            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                            int iF3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                            int i15 = iD;
                            if (i15 > 0 && iF3 < i13) {
                                String quantityString3 = view6.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_min_cover_msg, i13, Integer.valueOf(i13));
                                quantityString3.getClass();
                                in.swiggy.dls.componentkit.snackbar.helpers.c.v(view6, quantityString3);
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF3, i14, quantityString3);
                                return;
                            }
                            if (i15 > 0) {
                                String quantityString4 = view6.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_less_covers_msg, i15, Integer.valueOf(i15));
                                quantityString4.getClass();
                                in.swiggy.dls.componentkit.snackbar.helpers.c.v(view6, quantityString4);
                            } else {
                                String string3 = view6.getContext().getResources().getString(j.dls_ck_buy_deal_no_inventory_msg);
                                string3.getClass();
                                in.swiggy.dls.componentkit.snackbar.helpers.c.v(view6, string3);
                            }
                        }
                    });
                    if (context != null) {
                        if (z3) {
                            normalButton = normalButton2;
                            normalButton.setVisibility(0);
                        } else {
                            normalButton = normalButton2;
                            normalButton.setVisibility(8);
                        }
                        normalButton.setOnClickListener(new a0(7));
                    }
                    linearLayout4.addView(kVar.f10142e);
                    if (listIterator2.hasNext()) {
                        View view6 = new View(getContext());
                        view6.setLayoutParams(new LinearLayout.LayoutParams(-2, view6.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp)));
                        linearLayout4.addView(view6);
                    }
                    linearLayout2 = linearLayout4;
                    mVar = mVar2;
                    listIterator = listIterator2;
                    dlsTextView3 = dlsTextView4;
                    linearLayout = linearLayout3;
                    view = view2;
                    bVar = bVar2;
                    viewGroup = null;
                    z4 = false;
                } else {
                    str5 = str11;
                }
                z3 = false;
                radioButton.setChecked(z3);
                dlsTextView2 = mVar2.y;
                if (Intrinsics.e(dlsTextView2.getText(), "EXCLUSIVE")) {
                    Resources resources7 = getResources();
                    int i11 = j.dls_ck_combined_inv_selected_one_offer;
                    CharSequence text7 = dlsTextView2.getText();
                    if (hVar != null) {
                        str8 = hVar.f82560c;
                    } else {
                        str8 = null;
                    }
                    if (hVar != null) {
                        str9 = hVar.f82564g;
                    } else {
                        str9 = null;
                    }
                    if (str9 == null) {
                        spannedFromHtml4 = null;
                    } else {
                        spannedFromHtml4 = Html.fromHtml(str9, 0);
                    }
                    string2 = resources7.getString(i11, text7, str8, spannedFromHtml4, Integer.valueOf(iD));
                } else {
                    Resources resources8 = getResources();
                    int i12 = j.dls_ck_combined_inv_selected_reg_offer;
                    CharSequence text8 = dlsTextView2.getText();
                    if (hVar != null) {
                        str6 = hVar.f82560c;
                    } else {
                        str6 = null;
                    }
                    if (hVar != null) {
                        str7 = hVar.f82564g;
                    } else {
                        str7 = null;
                    }
                    if (str7 == null) {
                        spannedFromHtml3 = null;
                    } else {
                        spannedFromHtml3 = Html.fromHtml(str7, 0);
                    }
                    string2 = resources8.getString(i12, text8, str6, spannedFromHtml3, Integer.valueOf(iD));
                }
                string2.getClass();
                Context context7 = getContext();
                context7.getClass();
                zP = in.swiggy.android.widget.instamart.grid.di.a.p(context7);
                constraintLayout.setClickable(true);
                if (zP) {
                    constraintLayout.setFocusable(true);
                    constraintLayout.setFocusableInTouchMode(true);
                } else {
                    constraintLayout.setFocusable(false);
                    constraintLayout.setFocusableInTouchMode(false);
                }
                x0.o(constraintLayout, new b(string2, z3, this));
                constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view7) {
                        in.swiggy.dls.common_component_kit.model.e eVar5 = eVar4;
                        String str16 = eVar5.f79624c;
                        int i13 = DealOfferListItem.f82641d;
                        boolean z6 = eVar5.o;
                        o oVar = eVar5.f79630i;
                        int i14 = eVar5.n;
                        int i15 = eVar5.f79634m;
                        String str17 = str5;
                        int i16 = iNextIndex;
                        if (z6) {
                            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                            int iF2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                            if (iF2 < i15) {
                                String quantityString = view7.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_min_cover_msg, i15, Integer.valueOf(i15));
                                quantityString.getClass();
                                in.swiggy.dls.componentkit.snackbar.helpers.c.v(view7, quantityString);
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF2, i16, quantityString);
                                return;
                            }
                            if (iF2 > i14) {
                                String quantityString2 = view7.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_max_cover_msg, i15, Integer.valueOf(i14));
                                quantityString2.getClass();
                                in.swiggy.dls.componentkit.snackbar.helpers.c.v(view7, quantityString2);
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF2, i16, quantityString2);
                                return;
                            }
                            if (!StringsKt.T(oVar.f79676a)) {
                                oVar.f79677c.invoke(oVar, eVar5);
                                return;
                            } else {
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.j(eVar5, Integer.valueOf(i16));
                                return;
                            }
                        }
                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                        int iF3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                        int i17 = iD;
                        if (i17 > 0 && iF3 < i15) {
                            String quantityString3 = view7.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_min_cover_msg, i15, Integer.valueOf(i15));
                            quantityString3.getClass();
                            in.swiggy.dls.componentkit.snackbar.helpers.c.v(view7, quantityString3);
                            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.m(str17, str16, iF3, i16, quantityString3);
                            return;
                        }
                        if (i17 > 0) {
                            String quantityString4 = view7.getContext().getResources().getQuantityString(in.swiggy.dls.do_component_kit.h.dls_ck_buy_deal_less_covers_msg, i17, Integer.valueOf(i17));
                            quantityString4.getClass();
                            in.swiggy.dls.componentkit.snackbar.helpers.c.v(view7, quantityString4);
                        } else {
                            String string3 = view7.getContext().getResources().getString(j.dls_ck_buy_deal_no_inventory_msg);
                            string3.getClass();
                            in.swiggy.dls.componentkit.snackbar.helpers.c.v(view7, string3);
                        }
                    }
                });
                if (context != null) {
                    if (z3) {
                        normalButton = normalButton2;
                        normalButton.setVisibility(0);
                    } else {
                        normalButton = normalButton2;
                        normalButton.setVisibility(8);
                    }
                    normalButton.setOnClickListener(new a0(7));
                }
                linearLayout4.addView(kVar.f10142e);
                if (listIterator2.hasNext()) {
                    View view7 = new View(getContext());
                    view7.setLayoutParams(new LinearLayout.LayoutParams(-2, view7.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp)));
                    linearLayout4.addView(view7);
                }
                linearLayout2 = linearLayout4;
                mVar = mVar2;
                listIterator = listIterator2;
                dlsTextView3 = dlsTextView4;
                linearLayout = linearLayout3;
                view = view2;
                bVar = bVar2;
                viewGroup = null;
                z4 = false;
            }
            LinearLayout linearLayout5 = linearLayout;
            View view8 = view;
            DlsTextView dlsTextView10 = dlsTextView3;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.b bVar3 = bVar;
            String str16 = bVar3 != null ? bVar3.f82572a : null;
            if (str16 == null || str16.length() == 0) {
                linearLayout5.getClass();
                in.swiggy.android.nux.fragments.b.P(linearLayout5, false);
                view8.getClass();
                in.swiggy.android.nux.fragments.b.P(view8, false);
                return;
            }
            view8.getClass();
            in.swiggy.android.nux.fragments.b.n0(view8, false);
            linearLayout5.getClass();
            in.swiggy.android.nux.fragments.b.n0(linearLayout5, false);
            if (bVar3 == null || (textColor = bVar3.b) == null) {
                dlsTextView = dlsTextView10;
            } else {
                dlsTextView = dlsTextView10;
                dlsTextView.setTextColor(textColor);
            }
            if (bVar3 == null || (str2 = bVar3.f82572a) == null) {
                spannedFromHtml = null;
            } else {
                try {
                    spannedFromHtml = Html.fromHtml(str2, 0);
                } catch (Exception unused4) {
                    spannedFromHtml = null;
                }
            }
            dlsTextView.setText(spannedFromHtml);
            if (bVar3 == null || (str = bVar3.f82573c) == null || str.length() == 0) {
                return;
            }
            dlsTextView.setOnClickListener(new q(cVar, 13));
        }
    }

    private final void setOneImage(e imageData) {
        String strB = imageData.b.b(-1, -1, imageData.f45173a);
        in.swiggy.android.dls.imageloading.g gVar = imageData.f45174c;
        AppCompatImageView appCompatImageView = this.b.A;
        appCompatImageView.getClass();
        gVar.a(strB, appCompatImageView, new in.swiggy.dls.componentkit.snackbar.helpers.c(1));
    }

    public final boolean l() {
        c cVar = this.model;
        if (cVar == null) {
            return false;
        }
        List<in.swiggy.dls.common_component_kit.model.e> list = cVar.f82576c;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (in.swiggy.dls.common_component_kit.model.e eVar : list) {
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
            String str = eVar.f79623a;
            str.getClass();
            in.swiggy.dls.common_component_kit.model.e eVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82587d;
            if (eVar2 != null && Intrinsics.e(eVar2.f79623a, str)) {
                return true;
            }
        }
        return false;
    }

    public void setDataModel(@NotNull c model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m432getDataModel() {
        return this.model;
    }
}
