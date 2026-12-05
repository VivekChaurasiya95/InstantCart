package in.swiggy.dls.common_component_kit.view.dotIndicator.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import in.swiggy.android.dls.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends FrameLayout implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f79896a;
    public final AppCompatTextView b;

    public d(Context context) {
        super(context, null, 0);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f79896a = paint;
        Resources resources = context.getResources();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1.0f, resources != null ? resources.getDisplayMetrics() : null);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        appCompatTextView.setGravity(17);
        appCompatTextView.setPadding(0, iApplyDimension, 0, 0);
        appCompatTextView.setTextAppearance(q.TextAppearance_Swiggy_Body3_Medium);
        this.b = appCompatTextView;
        addView(appCompatTextView);
        setWillNotDraw(false);
    }

    @NotNull
    public final ColorStateList getTextColors() {
        ColorStateList textColors = this.b.getTextColors();
        textColors.getClass();
        return textColors;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        float fMin = Math.min(width, height) / 2.0f;
        canvas.drawRoundRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height, fMin, fMin, this.f79896a);
        super.onDraw(canvas);
    }

    public void setBackgroundAlpha(int i2) {
        this.f79896a.setAlpha(i2);
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setColor(int i2) {
        this.f79896a.setColor(i2);
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setDotShadow(Integer num) {
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setDrawShadow(Boolean bool) {
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.view.c
    public void setStrokeColor(Integer num) {
    }

    public final void setText(@NotNull String str) {
        str.getClass();
        this.b.setText(str);
    }

    public final void setTextColor(@NotNull ColorStateList colorStateList) {
        colorStateList.getClass();
        this.b.setTextColor(colorStateList);
    }

    public final void setTextStyle(int i2) {
        this.b.setTextAppearance(i2);
    }

    public final void setTextColor(int i2) {
        this.b.setTextColor(i2);
    }
}
