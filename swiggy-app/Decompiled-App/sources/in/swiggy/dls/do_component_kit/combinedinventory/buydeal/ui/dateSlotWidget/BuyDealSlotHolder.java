package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.ui.platform.q;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.x0;
import androidx.databinding.h;
import com.google.android.material.textview.MaterialTextView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.f;
import in.swiggy.dls.do_component_kit.d;
import in.swiggy.dls.do_component_kit.databinding.h0;
import in.swiggy.dls.do_component_kit.e;
import in.swiggy.dls.do_component_kit.g;
import in.swiggy.dls.do_component_kit.j;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/BuyDealSlotHolder;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/c;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/manager/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/c;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/c;)V", "value", "a", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/c;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BuyDealSlotHolder extends ConstraintLayout implements in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c model;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h0 f82608d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyDealSlotHolder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82592i.add(this);
        this.b = context.getResources().getDimensionPixelSize(d.dls_ck_dimen_5dp);
        this.f82607c = context.getResources().getDimensionPixelSize(d.dls_ck_dimen_2dp);
        this.f82608d = (h0) h.d(LayoutInflater.from(context), g.dls_ck_item_buydeal_slots, this, true, null);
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
    private final void setModel(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar) {
        this.model = cVar;
        if (cVar != null) {
            int i2 = cVar.f82534e;
            cVar.n = i2 == 0;
            Context context = getContext();
            int i3 = j.dls_ck_combined_selected_slot_content_desc;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar2 = this.model;
            String string = context.getString(i3, cVar2 != null ? cVar2.b : null, cVar2 != null ? cVar2.f82537h : null);
            string.getClass();
            Context context2 = getContext();
            context2.getClass();
            boolean zP = in.swiggy.android.widget.instamart.grid.di.a.p(context2);
            setClickable(true);
            if (zP) {
                setFocusable(true);
                setFocusableInTouchMode(true);
            } else {
                setFocusable(false);
                setFocusableInTouchMode(false);
            }
            x0.o(this, new q(3, cVar, string, this));
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = getResources().getDimensionPixelSize(d.dls_ck_dimen_0dp);
                setLayoutParams(marginLayoutParams);
            }
            h0 h0Var = this.f82608d;
            View view = h0Var.f10142e;
            MaterialTextView materialTextView = h0Var.x;
            CardContainer cardContainer = h0Var.A;
            DlsTextView dlsTextView = h0Var.y;
            DlsTextView dlsTextView2 = h0Var.z;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.rightMargin = getResources().getDimensionPixelSize(d.dls_ck_dimen_8dp);
            }
            cardContainer.getLayoutParams().height = getResources().getDimensionPixelSize(d.dls_ck_dimen_44dp);
            dlsTextView2.setTextStyleV2(TextStyleV2.CAPTION_NEUTRAL_BOLD);
            m(this.model);
            n(this.model);
            String str = cVar.b;
            String string2 = cVar.f82537h;
            String str2 = cVar.f82538i;
            f fVar = cVar.f82535f;
            dlsTextView2.setText(str);
            materialTextView.getClass();
            in.swiggy.android.nux.fragments.b.P(materialTextView, false);
            if (str2.length() != 0) {
                in.swiggy.android.nux.fragments.b.n0(materialTextView, false);
                materialTextView.setText(str2);
                Integer numL = l(cVar.f82539j);
                if (numL != null) {
                    materialTextView.setTextColor(numL.intValue());
                }
                materialTextView.setBackgroundResource(e.dls_ck_rounded_subtel_neg_without_border);
                int i4 = this.b;
                int i5 = this.f82607c;
                materialTextView.setPadding(i4, i5, i4, i5);
                ImageView imageView = h0Var.w;
                imageView.getClass();
                in.swiggy.android.nux.fragments.b.P(imageView, false);
            }
            if (StringsKt.T(string2)) {
                dlsTextView.getClass();
                in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
            } else {
                dlsTextView.getClass();
                in.swiggy.android.nux.fragments.b.n0(dlsTextView, false);
                if (i2 == 0) {
                    string2 = getResources().getString(j.dls_ck_sold_out);
                }
                dlsTextView.setText(string2);
            }
            if (i2 == 0) {
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d dVar = fVar.f82557c;
                cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.commonsui.ui.g.dimen_100dp), in.swiggy.android.dls.cardcontainer.h.f44054a, dVar.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
                dlsTextView2.setTextColor(dVar.f82544c);
                dlsTextView.setTextColor(dVar.f82545d);
            }
        }
    }

    public final Integer l(String str) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        Context context = getContext();
        context.getClass();
        Context context2 = getContext();
        context2.getClass();
        return Integer.valueOf(in.swiggy.android.dlsutils.a.d(context, str, in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.colorPrimaryDineout), null));
    }

    public final void m(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar) {
        if (cVar != null) {
            f fVar = cVar.f82535f;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d dVar = fVar.f82556a;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
            boolean zE = Intrinsics.e(cVar2 != null ? cVar2.f82533d : null, cVar.f82533d);
            in.swiggy.android.dls.cardcontainer.h hVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
            h0 h0Var = this.f82608d;
            if (!zE || cVar.n) {
                CardContainer cardContainer = h0Var.A;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d dVar2 = fVar.b;
                cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(dVar2.f82543a, new in.swiggy.android.dls.cardcontainer.d(d.dls_ck_dimen_10dp), hVar, dVar2.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
                return;
            }
            CardContainer cardContainer2 = h0Var.A;
            CardThemeColor cardThemeColor = dVar.b;
            in.swiggy.android.dls.cardcontainer.d dVar3 = new in.swiggy.android.dls.cardcontainer.d(d.dls_ck_dimen_10dp);
            Context context = getContext();
            context.getClass();
            cardContainer2.setDataModel(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.widget.instamart.grid.di.a.p(context) ? new k(CardThemeColor.COLOR_BORDER_SELECTED, 3.0f) : dVar.f82543a, dVar3, hVar, cardThemeColor, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        }
    }

    public final void n(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar) {
        if (cVar != null) {
            String str = cVar.f82539j;
            f fVar = cVar.f82535f;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d dVar = fVar.b;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d dVar2 = fVar.f82557c;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.d dVar3 = fVar.f82556a;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
            boolean zE = Intrinsics.e(cVar2 != null ? cVar2.f82533d : null, cVar.f82533d);
            h0 h0Var = this.f82608d;
            if (zE && !cVar.n) {
                h0Var.z.setTextColor(dVar3.f82544c);
                h0Var.y.setTextColor(dVar3.f82545d);
                Integer numL = l(str);
                if (numL != null) {
                    h0Var.x.setTextColor(numL.intValue());
                    return;
                }
                return;
            }
            if (!cVar.n) {
                h0Var.z.setTextColor(dVar.f82544c);
                h0Var.y.setTextColor(dVar.f82545d);
                Integer numL2 = l(str);
                if (numL2 != null) {
                    h0Var.x.setTextColor(numL2.intValue());
                    return;
                }
                return;
            }
            h0Var.z.setTextColor(dVar2.f82544c);
            h0Var.y.setTextColor(dVar2.f82545d);
            int iIntValue = cVar.f82540k.intValue();
            MaterialTextView materialTextView = h0Var.x;
            Context context = getContext();
            context.getClass();
            materialTextView.setTextColor(in.swiggy.android.feature.logout.a.g0(context, iIntValue));
        }
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c
    public final void p0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar) {
        aVar.getClass();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar = this.model;
        if (cVar != null) {
            if (cVar.n) {
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
                if (Intrinsics.e(cVar2 != null ? cVar2.f82533d : null, cVar.f82533d)) {
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c = null;
                    Iterator it = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82594k.iterator();
                    while (it.hasNext()) {
                        ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e) it.next()).i();
                    }
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82587d = null;
                    Iterator it2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82595l.iterator();
                    while (it2.hasNext()) {
                        ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d) it2.next()).J();
                    }
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.g();
                }
            }
            m(this.model);
            n(this.model);
        }
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c m426getDataModel() {
        return this.model;
    }
}
