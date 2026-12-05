package in.swiggy.android.commonsFeature.views;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.h;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.glide.e;
import in.swiggy.android.commonsui.ui.databinding.b;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.tejas.commons.feature.listing.base.CroutonData;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes4.dex */
public class CommonCroutonView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f32085a;
    public e b;

    public CommonCroutonView(Context context) {
        super(context);
        a(context);
    }

    public void a(Context context) {
        this.f32085a = (b) h.d(LayoutInflater.from(getContext()), l.crouton_view, this, true, null);
        this.b = (e) c.d(context);
    }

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

    public void setCroutonData(CroutonData croutonData) {
        if (croutonData == null) {
            return;
        }
        setTitle(croutonData.mTitle);
        setText(croutonData.mMessage);
        setIconCloudinaryImageId(croutonData.mIconId);
        setBackgroundColor(croutonData.mBackgroundColor);
    }

    public void setIcon(int i2) {
        b bVar = this.f32085a;
        if (i2 <= 0) {
            bVar.x.setVisibility(8);
        } else {
            bVar.x.setImageResource(i2);
            this.f32085a.x.setVisibility(0);
        }
    }

    public void setIconCloudinaryImageId(String str) {
        if (d.a0(str)) {
            return;
        }
        this.f32085a.x.setVisibility(0);
        this.b.t(m.s(-1, -1, getContext(), str)).P(this.f32085a.x);
    }

    public void setText(CharSequence charSequence) {
        this.f32085a.z.setText(charSequence);
        this.f32085a.z.setVisibility(0);
    }

    public void setTitle(CharSequence charSequence) {
        boolean zE0 = d.e0(charSequence);
        b bVar = this.f32085a;
        if (!zE0) {
            bVar.A.setVisibility(8);
        } else {
            bVar.A.setText(charSequence);
            this.f32085a.A.setVisibility(0);
        }
    }

    public CommonCroutonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public CommonCroutonView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }

    public CommonCroutonView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        a(context);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        this.f32085a.y.setBackgroundColor(i2);
    }
}
