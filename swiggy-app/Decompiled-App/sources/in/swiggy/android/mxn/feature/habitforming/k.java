package in.swiggy.android.mxn.feature.habitforming;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.View;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f58905a;
    public final /* synthetic */ b b;

    public k(View view, b bVar) {
        this.f58905a = view;
        this.b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f58905a;
        try {
            MaterialCardView materialCardView = view instanceof MaterialCardView ? (MaterialCardView) view : null;
            Float fValueOf = materialCardView != null ? Float.valueOf(materialCardView.getRadius()) : null;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Path path = new Path();
            if (fValueOf == null || fValueOf.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                path.addRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getWidth(), view.getHeight(), Path.Direction.CW);
            } else {
                path.addRoundRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((MaterialCardView) view).getWidth(), ((MaterialCardView) view).getHeight(), fValueOf.floatValue(), fValueOf.floatValue(), Path.Direction.CW);
            }
            int iSave = canvas.save();
            canvas.clipPath(path);
            try {
                view.draw(canvas);
                canvas.restoreToCount(iSave);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                float f2 = iArr[1];
                if (bitmapCreateBitmap.isRecycled() || bitmapCreateBitmap.getWidth() <= 0 || bitmapCreateBitmap.getHeight() <= 0) {
                    bitmapCreateBitmap.recycle();
                } else {
                    kotlinx.coroutines.n.w(in.swiggy.android.widget.griddishfirst.view.di.a.E(view), null, null, new HabitFormingBindingAdaptersKt$captureViewSnapshot$1$1$2(this.b, bitmapCreateBitmap, f2, null), 3);
                }
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        } catch (Exception unused) {
        }
    }
}
