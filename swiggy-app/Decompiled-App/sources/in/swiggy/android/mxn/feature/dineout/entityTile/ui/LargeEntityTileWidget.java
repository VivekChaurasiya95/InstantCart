package in.swiggy.android.mxn.feature.dineout.entityTile.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import com.google.android.material.card.MaterialCardView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mxn.databinding.r1;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k;
import in.swiggy.android.mxn.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0013R*\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lin/swiggy/android/mxn/feature/dineout/entityTile/ui/LargeEntityTileWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/mxn/feature/dineout/entityTile/model/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/android/dls/imageloading/e;", "imageData", "", "setImage", "(Lin/swiggy/android/dls/imageloading/e;)V", "getDataModel", "()Lin/swiggy/android/mxn/feature/dineout/entityTile/model/a;", "model", "setDataModel", "(Lin/swiggy/android/mxn/feature/dineout/entityTile/model/a;)V", "Lin/swiggy/android/mxn/feature/dineout/entityTile/viewModel/k;", "viewModel", "setVm", "(Lin/swiggy/android/mxn/feature/dineout/entityTile/viewModel/k;)V", "value", "a", "Lin/swiggy/android/mxn/feature/dineout/entityTile/model/a;", "setModel", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "getPostMuteIconClick", "()Lkotlin/jvm/functions/Function0;", "setPostMuteIconClick", "(Lkotlin/jvm/functions/Function0;)V", "postMuteIconClick", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LargeEntityTileWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public in.swiggy.android.mxn.feature.dineout.entityTile.model.a model;
    public final r1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public Function0 postMuteIconClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LargeEntityTileWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (r1) h.d(LayoutInflater.from(context), l.large_entity_tile_widget, this, true, null);
    }

    private final void setImage(in.swiggy.android.dls.imageloading.e imageData) {
        in.swiggy.android.dls.imageloading.h hVar = imageData.b;
        String str = imageData.f45173a;
        r1 r1Var = this.b;
        String strB = hVar.b(r1Var.B.getHeight(), r1Var.B.getWidth(), str);
        in.swiggy.android.dls.imageloading.g gVar = imageData.f45174c;
        AppCompatImageView appCompatImageView = r1Var.z;
        appCompatImageView.getClass();
        gVar.a(strB, appCompatImageView, new g(this, 0));
    }

    private final void setModel(in.swiggy.android.mxn.feature.dineout.entityTile.model.a aVar) {
        int color;
        int iArgb;
        this.model = aVar;
        if (aVar != null) {
            ThemeType themeType = aVar.f58498h;
            r1 r1Var = this.b;
            DlsTextView dlsTextView = r1Var.C;
            DlsTextView dlsTextView2 = r1Var.y;
            DlsTextView dlsTextView3 = r1Var.F;
            DlsTextView dlsTextView4 = r1Var.x;
            DlsTextView dlsTextView5 = r1Var.E;
            dlsTextView.C(themeType);
            DlsTextView dlsTextView6 = r1Var.C;
            dlsTextView6.getClass();
            in.swiggy.android.menupage.fragment.g.z(dlsTextView6, aVar.f58492a, true);
            dlsTextView5.C(themeType);
            in.swiggy.android.menupage.fragment.g.z(dlsTextView5, aVar.b, true);
            dlsTextView4.C(themeType);
            in.swiggy.android.menupage.fragment.g.z(dlsTextView4, aVar.f58493c, true);
            dlsTextView3.C(themeType);
            in.swiggy.android.menupage.fragment.g.z(dlsTextView3, aVar.f58494d, true);
            dlsTextView2.C(themeType);
            in.swiggy.android.menupage.fragment.g.z(dlsTextView2, aVar.f58495e, true);
            MaterialCardView materialCardView = r1Var.G;
            materialCardView.getClass();
            List list = aVar.f58496f;
            if (!list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                int iMax = Math.max(0, 4 - list.size());
                try {
                    color = Color.parseColor((String) CollectionsKt.U(list));
                } catch (Exception unused) {
                    color = -16777216;
                }
                for (int i2 = 0; i2 < iMax; i2++) {
                    arrayList.add(Integer.valueOf(color));
                }
                int i3 = 0;
                for (Object obj : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        a0.p();
                        throw null;
                    }
                    try {
                        iArgb = Color.parseColor((String) obj);
                    } catch (Exception unused2) {
                        iArgb = -16777216;
                    }
                    if (i3 == list.size() - 1) {
                        iArgb = Color.argb(191, Color.red(iArgb), Color.green(iArgb), Color.blue(iArgb));
                    }
                    arrayList.add(Integer.valueOf(iArgb));
                    i3 = i4;
                }
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, CollectionsKt.D0(arrayList));
                gradientDrawable.setCornerRadius(materialCardView.getRadius());
                materialCardView.setBackground(gradientDrawable);
            }
            in.swiggy.android.dls.imageloading.e eVar = aVar.f58497g;
            AppCompatImageView appCompatImageView = r1Var.z;
            if (eVar != null) {
                appCompatImageView.getClass();
                appCompatImageView.setVisibility(0);
                setImage(eVar);
            } else {
                appCompatImageView.getClass();
                appCompatImageView.setVisibility(8);
                r1Var.B.setStrokeWidth(r1Var.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_6dp));
            }
            r1Var.A.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 19));
        }
    }

    public final Function0<Unit> getPostMuteIconClick() {
        return this.postMuteIconClick;
    }

    public void setDataModel(@NotNull in.swiggy.android.mxn.feature.dineout.entityTile.model.a model) {
        model.getClass();
        setModel(model);
    }

    public final void setPostMuteIconClick(Function0<Unit> function0) {
        this.postMuteIconClick = function0;
    }

    public final void setVm(@NotNull k viewModel) {
        viewModel.getClass();
        this.b.Z(viewModel);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.mxn.feature.dineout.entityTile.model.a m308getDataModel() {
        return this.model;
    }
}
