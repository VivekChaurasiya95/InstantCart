package in.swiggy.android.commonsFeature.views;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.databinding.h;
import androidx.databinding.z;
import com.bumptech.glide.d;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.glide.e;
import in.swiggy.android.commonsui.ui.databinding.c;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.tejas.commons.feature.listing.base.CroutonData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class CommonCroutonViewV4 extends CommonCroutonView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f32086c;

    public /* synthetic */ CommonCroutonViewV4(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    @Override // in.swiggy.android.commonsFeature.views.CommonCroutonView
    public final void a(Context context) {
        z zVarD = h.d(LayoutInflater.from(getContext()), l.crouton_view_v4, this, true, null);
        zVarD.getClass();
        setCroutonViewV4Binding((c) zVarD);
        context.getClass();
        this.b = (e) com.bumptech.glide.c.b(context).f(context);
    }

    @NotNull
    public final c getCroutonViewV4Binding() {
        c cVar = this.f32086c;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("croutonViewV4Binding");
        throw null;
    }

    @Override // in.swiggy.android.commonsFeature.views.CommonCroutonView
    public void setBackgroundColor(String str) {
        if (d.a0(str)) {
            return;
        }
        try {
            setBackgroundColor(Color.parseColor(str));
        } catch (Throwable th) {
            w.l("CommonCroutonView", th);
        }
    }

    @Override // in.swiggy.android.commonsFeature.views.CommonCroutonView
    public void setCroutonData(CroutonData croutonData) {
        if (croutonData == null) {
            return;
        }
        setTitle(croutonData.mTitle);
        setText(croutonData.mMessage);
        setIconCloudinaryImageId(croutonData.mIconId);
        setBackgroundColor(croutonData.mBackgroundColor);
    }

    public final void setCroutonViewV4Binding(@NotNull c cVar) {
        cVar.getClass();
        this.f32086c = cVar;
    }

    @Override // in.swiggy.android.commonsFeature.views.CommonCroutonView
    public void setIcon(int i2) {
        if (i2 <= 0) {
            getCroutonViewV4Binding().y.setVisibility(8);
        } else {
            getCroutonViewV4Binding().y.setImageResource(i2);
            getCroutonViewV4Binding().y.setVisibility(0);
        }
    }

    @Override // in.swiggy.android.commonsFeature.views.CommonCroutonView
    public void setIconCloudinaryImageId(String str) {
        if (d.a0(str)) {
            return;
        }
        getCroutonViewV4Binding().y.setVisibility(0);
        this.b.t(m.s(-1, -1, getContext(), str)).P(getCroutonViewV4Binding().y);
    }

    @Override // in.swiggy.android.commonsFeature.views.CommonCroutonView
    public void setText(CharSequence charSequence) {
        getCroutonViewV4Binding().A.setText(charSequence);
        getCroutonViewV4Binding().A.setVisibility(0);
    }

    @Override // in.swiggy.android.commonsFeature.views.CommonCroutonView
    public void setTitle(CharSequence charSequence) {
        if (!d.e0(charSequence)) {
            getCroutonViewV4Binding().B.setVisibility(8);
        } else {
            getCroutonViewV4Binding().B.setText(charSequence);
            getCroutonViewV4Binding().B.setVisibility(0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonCroutonViewV4(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonCroutonViewV4(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonCroutonViewV4(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    @Override // in.swiggy.android.commonsFeature.views.CommonCroutonView, android.view.View
    public void setBackgroundColor(int i2) {
        getCroutonViewV4Binding().z.setBackgroundColor(i2);
    }
}
