package in.swiggy.dls.componentkit.highlights.ui;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.dinersone.dineoutHalfCard.f;
import in.swiggy.android.dls.databinding.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.highlights.datamodels.a;
import in.swiggy.dls.componentkit.highlights.datamodels.b;
import in.swiggy.dls.componentkit.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH$¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH$¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\r¨\u0006\u001a"}, d2 = {"Lin/swiggy/dls/componentkit/highlights/ui/BaseHighlightsComponent;", "Landroid/widget/HorizontalScrollView;", "", "Lin/swiggy/dls/componentkit/highlights/datamodels/b;", "Landroid/view/View;", "root", "", "setMargins", "(Landroid/view/View;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/highlights/datamodels/b;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/highlights/datamodels/b;)V", "", "getHorizontalPadding", "()I", "getVerticalPadding", "Lin/swiggy/android/dls/textview/DlsTextView;", "primaryText", "setYTranslation", "(Lin/swiggy/android/dls/textview/DlsTextView;)V", "value", "a", "Lin/swiggy/dls/componentkit/highlights/datamodels/b;", "setModel", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseHighlightsComponent extends HorizontalScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public b model;

    private final void setMargins(View root) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(e.dls_ck_dimen_6dp);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMargins(0, 0, dimensionPixelSize, 0);
        root.setLayoutParams(marginLayoutParams);
    }

    private final void setModel(b bVar) {
        this.model = bVar;
        if (bVar != null) {
            List list = bVar.f80907a;
            int i2 = 0;
            View childAt = getChildAt(0);
            ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup == null) {
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(0);
                addView(linearLayout);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    c((a) it.next(), linearLayout);
                }
                return;
            }
            int childCount = viewGroup.getChildCount();
            int size = list.size();
            if (size < childCount) {
                while (i2 < size) {
                    a aVar = (a) list.get(i2);
                    View childAt2 = viewGroup.getChildAt(i2);
                    childAt2.getClass();
                    a(aVar, childAt2);
                    i2++;
                }
                viewGroup.removeViews(size, childCount - size);
                return;
            }
            while (i2 != childCount) {
                a aVar2 = (a) list.get(i2);
                View childAt3 = viewGroup.getChildAt(i2);
                childAt3.getClass();
                a(aVar2, childAt3);
                i2++;
            }
            while (i2 != size) {
                c((a) list.get(i2), viewGroup);
                i2++;
            }
        }
    }

    public final void a(a aVar, View view) {
        h hVarB = h.b(view);
        LinearLayout linearLayout = (LinearLayout) hVarB.f44996e;
        linearLayout.getClass();
        d(aVar, linearLayout);
        DlsTextView dlsTextView = (DlsTextView) hVarB.b;
        dlsTextView.setText(aVar.f80903a);
        TextColor textColor = aVar.b;
        if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
        TextStyleV2 textStyleV2 = aVar.f80906e;
        if (textStyleV2 == null) {
            textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        }
        dlsTextView.setTextStyleV2(textStyleV2);
        b((ShapeableImageView) hVarB.f44994c, aVar.f80905d);
    }

    public final void b(ShapeableImageView shapeableImageView, in.swiggy.android.dls.imageloading.e eVar) {
        String str;
        String str2;
        if (eVar != null && (str2 = eVar.f45173a) != null && StringsKt.T(str2)) {
            androidx.work.impl.utils.a.f(shapeableImageView, false);
            return;
        }
        androidx.work.impl.utils.a.q(shapeableImageView, false);
        if (eVar == null || (str = eVar.f45173a) == null) {
            return;
        }
        eVar.f45174c.a(eVar.b.b(getLayoutParams().height, 0, str), shapeableImageView, new j(22, shapeableImageView, this));
    }

    public final void c(a aVar, ViewGroup viewGroup) {
        h hVarB = h.b(LayoutInflater.from(getContext()).inflate(i.dls_ck_highlight_item, (ViewGroup) null, false));
        LinearLayout linearLayout = (LinearLayout) hVarB.f44995d;
        LinearLayout linearLayout2 = (LinearLayout) hVarB.f44996e;
        linearLayout2.getClass();
        d(aVar, linearLayout2);
        DlsTextView dlsTextView = (DlsTextView) hVarB.b;
        dlsTextView.setText(aVar.f80903a);
        int horizontalPadding = getHorizontalPadding();
        int verticalPadding = getVerticalPadding();
        linearLayout2.setPadding(horizontalPadding, verticalPadding, horizontalPadding, verticalPadding);
        TextColor textColor = aVar.b;
        if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
        TextStyleV2 textStyleV2 = aVar.f80906e;
        if (textStyleV2 == null) {
            textStyleV2 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
        }
        dlsTextView.setTextStyleV2(textStyleV2);
        b((ShapeableImageView) hVarB.f44994c, aVar.f80905d);
        linearLayout.getClass();
        setMargins(linearLayout);
        setYTranslation(dlsTextView);
        viewGroup.addView(linearLayout);
    }

    public final void d(a aVar, LinearLayout linearLayout) {
        TextColor textColor = aVar.f80904c;
        Integer numValueOf = textColor != null ? Integer.valueOf(textColor.getColorAttr()) : null;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Resources.Theme theme = getContext().getTheme();
            theme.getClass();
            linearLayout.setBackgroundColor(getContext().getColor(m.O(theme, iIntValue)));
        } else {
            linearLayout.setBackgroundColor(0);
        }
        linearLayout.setClipToOutline(true);
        linearLayout.setOutlineProvider(new f(16, getResources().getDimension(e.dls_ck_dimen_12dp), false));
    }

    public abstract int getHorizontalPadding();

    public abstract int getVerticalPadding();

    public void setDataModel(@NotNull b model) {
        model.getClass();
        setModel(model);
    }

    public abstract void setYTranslation(@NotNull DlsTextView primaryText);

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public b m366getDataModel() {
        return this.model;
    }
}
