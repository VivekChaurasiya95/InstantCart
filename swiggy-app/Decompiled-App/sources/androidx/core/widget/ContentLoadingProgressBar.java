package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes3.dex */
public class ContentLoadingProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f10029c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f10030a;
    public final b b;

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.core.widget.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.core.widget.b] */
    public ContentLoadingProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        final int i2 = 0;
        this.f10030a = new Runnable(this) { // from class: androidx.core.widget.b
            public final /* synthetic */ ContentLoadingProgressBar b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                ContentLoadingProgressBar contentLoadingProgressBar = this.b;
                switch (i3) {
                    case 0:
                        int i4 = ContentLoadingProgressBar.f10029c;
                        contentLoadingProgressBar.setVisibility(8);
                        break;
                    default:
                        int i5 = ContentLoadingProgressBar.f10029c;
                        System.currentTimeMillis();
                        contentLoadingProgressBar.setVisibility(0);
                        break;
                }
            }
        };
        final int i3 = 1;
        this.b = new Runnable(this) { // from class: androidx.core.widget.b
            public final /* synthetic */ ContentLoadingProgressBar b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                ContentLoadingProgressBar contentLoadingProgressBar = this.b;
                switch (i4) {
                    case 0:
                        int i5 = ContentLoadingProgressBar.f10029c;
                        contentLoadingProgressBar.setVisibility(8);
                        break;
                    default:
                        int i6 = ContentLoadingProgressBar.f10029c;
                        System.currentTimeMillis();
                        contentLoadingProgressBar.setVisibility(0);
                        break;
                }
            }
        };
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.f10030a);
        removeCallbacks(this.b);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f10030a);
        removeCallbacks(this.b);
    }

    public ContentLoadingProgressBar(Context context) {
        this(context, null);
    }
}
