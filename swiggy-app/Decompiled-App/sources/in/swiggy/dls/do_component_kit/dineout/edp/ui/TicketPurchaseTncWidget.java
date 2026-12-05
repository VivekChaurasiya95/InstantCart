package in.swiggy.dls.do_component_kit.dineout.edp.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.h;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.d;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.menuitem.d0;
import in.swiggy.dls.do_component_kit.databinding.p1;
import in.swiggy.dls.do_component_kit.dineout.edp.datamodel.g;
import java.util.ArrayList;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, d2 = {"Lin/swiggy/dls/do_component_kit/dineout/edp/ui/TicketPurchaseTncWidget;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/do_component_kit/dineout/edp/datamodel/g;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getMidEmphasisColor", "()I", "getDataModel", "()Lin/swiggy/dls/do_component_kit/dineout/edp/datamodel/g;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/dineout/edp/datamodel/g;)V", "value", "a", "Lin/swiggy/dls/do_component_kit/dineout/edp/datamodel/g;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketPurchaseTncWidget extends LinearLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f82747c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public g model;
    public final p1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketPurchaseTncWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (p1) h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_ticket_purchase_tnc_widget, this, true, null);
    }

    private final int getMidEmphasisColor() {
        Context context = getContext();
        context.getClass();
        return in.swiggy.android.feature.logout.a.g0(context, f.textColorMedEmphasis);
    }

    private final void setModel(g gVar) {
        this.model = gVar;
        if (gVar != null) {
            p1 p1Var = this.b;
            CardContainer cardContainer = p1Var.w;
            LinearLayout linearLayout = p1Var.x;
            DlsTextView dlsTextView = p1Var.z;
            d dVar = new d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_24dp);
            cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new k(CardThemeColor.COLOR_BORDER_SECONDARY), dVar, in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 32));
            DoTextInfoV2 doTextInfoV2 = gVar.f82720a;
            String str = doTextInfoV2.f79601a;
            dlsTextView.setText(str);
            a(gVar);
            boolean z = gVar.f82723e;
            AppCompatImageView appCompatImageView = p1Var.y;
            if (z) {
                appCompatImageView.setImageTintList(ColorStateList.valueOf(getMidEmphasisColor()));
                dlsTextView.setTextColor(TextColor.TEXT_COLOR_DISABLED);
                return;
            }
            appCompatImageView.setImageTintList(ColorStateList.valueOf(getMidEmphasisColor()));
            ArrayList<DoTextInfoV2> arrayList = gVar.f82721c;
            linearLayout.getClass();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(linearLayout.getContext());
            linearLayout.removeAllViews();
            for (DoTextInfoV2 doTextInfoV3 : arrayList) {
                View viewInflate = layoutInflaterFrom.inflate(in.swiggy.dls.do_component_kit.g.dls_ck_details_description, (ViewGroup) linearLayout, false);
                DlsTextView dlsTextView2 = (DlsTextView) viewInflate.findViewById(in.swiggy.dls.do_component_kit.f.purchase_tnc_textView);
                dlsTextView2.getClass();
                String str2 = doTextInfoV3.f79601a;
                in.swiggy.android.menupage.fragment.g.z(dlsTextView2, new DoTextInfoV2(8, TextColor.TEXT_COLOR_MED_EMPHASIS, doTextInfoV3.f79602c, str2), true);
                linearLayout.addView(viewInflate);
            }
            if (str != null && str.length() != 0) {
                dlsTextView.setTextColor(doTextInfoV2.b);
                TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
                if (textStyleV2 != null) {
                    dlsTextView.setTextStyleV2(textStyleV2);
                }
            }
            p1Var.w.setOnClickListener(new d0(11, gVar, this));
        }
    }

    public final void a(g gVar) {
        boolean z = gVar.b;
        p1 p1Var = this.b;
        if (z) {
            p1Var.y.setImageResource(i.dls_ic_chevron_up_12dp);
            LinearLayout linearLayout = p1Var.x;
            linearLayout.getClass();
            androidx.work.impl.utils.a.q(linearLayout, false);
            return;
        }
        p1Var.y.setImageResource(i.dls_ic_chevron_down_12dp);
        LinearLayout linearLayout2 = p1Var.x;
        linearLayout2.getClass();
        androidx.work.impl.utils.a.f(linearLayout2, false);
    }

    public void setDataModel(@NotNull g model) {
        model.getClass();
        setModel(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public g m436getDataModel() {
        return this.model;
    }
}
