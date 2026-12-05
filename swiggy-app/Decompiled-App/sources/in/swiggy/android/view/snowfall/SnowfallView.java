package in.swiggy.android.view.snowfall;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class SnowfallView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68316a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f68318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f68319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f68320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f68321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f68322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f68323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f[] f68324j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f68325k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SnowCollectionView f68326l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnowfallView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.f68316a = 120;
        this.b = 245;
        this.f68317c = AnalyticsEvent.EVENT_TYPE_LIMIT;
        this.f68318d = 15;
        this.f68319e = a(3);
        this.f68320f = a(8);
        this.f68321g = 5;
        this.f68322h = 8;
        setLayerType(1, null);
    }

    public final int a(int i2) {
        return (int) (i2 * getResources().getDisplayMetrics().density);
    }

    public final float getButtonY() {
        return this.f68325k;
    }

    public final SnowCollectionView getSnowCollectionView() {
        return this.f68326l;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f68323i = new e();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        e eVar = this.f68323i;
        if (eVar == null) {
            Intrinsics.l("updateSnowflakesThread");
            throw null;
        }
        eVar.quitSafely();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1 A[LOOP:1: B:24:0x0083->B:29:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba A[SYNTHETIC] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        int i2;
        SnowCollectionView snowCollectionView;
        f fVar;
        ArrayList arrayList;
        Iterator it;
        f fVar2;
        float f2;
        float f3;
        canvas.getClass();
        super.onDraw(canvas);
        f[] fVarArr = this.f68324j;
        if (fVarArr != null) {
            int length = fVarArr.length;
            int i3 = 0;
            boolean z2 = false;
            while (i3 < length) {
                f fVar3 = fVarArr[i3];
                boolean z3 = fVar3.f68348k;
                com.google.android.exoplayer2.text.ssa.c cVar = fVar3.b;
                if (z3) {
                    fVar3.a(canvas);
                    if (fVar3.f68346i >= this.f68325k - fVar3.f68340c) {
                        snowCollectionView = this.f68326l;
                        if (snowCollectionView != null) {
                            double d2 = (int) (8.0f * snowCollectionView.getResources().getDisplayMetrics().density);
                            double d3 = fVar3.f68345h;
                            fVar = new f(fVar3.f68339a, cVar);
                            fVar.f68340c = fVar3.f68340c;
                            fVar.f68341d = fVar3.f68341d;
                            fVar.f68342e = fVar3.f68342e;
                            fVar.f68343f = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                            fVar.f68344g = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                            fVar.f68345h = d3;
                            fVar.f68346i = d2;
                            fVar.f68348k = false;
                            arrayList = snowCollectionView.f68302a;
                            if (arrayList == null) {
                                it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        fVar2 = (f) it.next();
                                        f2 = (float) (fVar2.f68345h - fVar.f68345h);
                                        i2 = length;
                                        f3 = (float) (fVar2.f68346i - fVar.f68346i);
                                        if (Math.sqrt((f3 * f3) + (f2 * f2)) >= (fVar2.f68340c + fVar.f68340c) / 2) {
                                            length = i2;
                                        }
                                    } else {
                                        i2 = length;
                                        arrayList.add(fVar);
                                        snowCollectionView.invalidate();
                                    }
                                }
                            } else {
                                it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        fVar2 = (f) it.next();
                                        f2 = (float) (fVar2.f68345h - fVar.f68345h);
                                        i2 = length;
                                        f3 = (float) (fVar2.f68346i - fVar.f68346i);
                                        if (Math.sqrt((f3 * f3) + (f2 * f2)) >= (fVar2.f68340c + fVar.f68340c) / 2) {
                                            length = i2;
                                        }
                                    } else {
                                        i2 = length;
                                        arrayList.add(fVar);
                                        snowCollectionView.invalidate();
                                    }
                                }
                            }
                        } else {
                            i2 = length;
                        }
                        fVar3.f68348k = true;
                    } else {
                        i2 = length;
                    }
                    z2 = true;
                } else {
                    double d4 = fVar3.f68346i;
                    if (d4 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d4 >= cVar.b) {
                        i2 = length;
                    } else {
                        fVar3.a(canvas);
                        if (fVar3.f68346i >= this.f68325k - fVar3.f68340c) {
                            snowCollectionView = this.f68326l;
                            if (snowCollectionView != null) {
                                double d5 = (int) (8.0f * snowCollectionView.getResources().getDisplayMetrics().density);
                                double d6 = fVar3.f68345h;
                                fVar = new f(fVar3.f68339a, cVar);
                                fVar.f68340c = fVar3.f68340c;
                                fVar.f68341d = fVar3.f68341d;
                                fVar.f68342e = fVar3.f68342e;
                                fVar.f68343f = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                fVar.f68344g = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                fVar.f68345h = d6;
                                fVar.f68346i = d5;
                                fVar.f68348k = false;
                                arrayList = snowCollectionView.f68302a;
                                if (arrayList == null && arrayList.isEmpty()) {
                                    i2 = length;
                                    arrayList.add(fVar);
                                    snowCollectionView.invalidate();
                                } else {
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            fVar2 = (f) it.next();
                                            f2 = (float) (fVar2.f68345h - fVar.f68345h);
                                            i2 = length;
                                            f3 = (float) (fVar2.f68346i - fVar.f68346i);
                                            if (Math.sqrt((f3 * f3) + (f2 * f2)) >= (fVar2.f68340c + fVar.f68340c) / 2) {
                                                length = i2;
                                            }
                                        } else {
                                            i2 = length;
                                            arrayList.add(fVar);
                                            snowCollectionView.invalidate();
                                        }
                                    }
                                }
                            } else {
                                i2 = length;
                            }
                            fVar3.f68348k = true;
                        } else {
                            i2 = length;
                        }
                        z2 = true;
                    }
                }
                i3++;
                length = i2;
            }
            z = z2;
        } else {
            z = false;
        }
        if (!z) {
            setVisibility(8);
            return;
        }
        e eVar = this.f68323i;
        if (eVar != null) {
            eVar.f68338a.post(new in.swiggy.android.mvvm.bindingadapters.c(this, 1));
        } else {
            Intrinsics.l("updateSnowflakesThread");
            throw null;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        in.swiggy.android.dochatbot.databinding.b bVar = new in.swiggy.android.dochatbot.databinding.b(20);
        int width = getWidth();
        int height = getHeight();
        Context context = getContext();
        context.getClass();
        com.google.android.exoplayer2.text.ssa.c cVar = new com.google.android.exoplayer2.text.ssa.c(width, height, this.b, this.f68317c, this.f68318d, this.f68319e, this.f68320f, this.f68321g, this.f68322h, context);
        int i6 = this.f68316a;
        f[] fVarArr = new f[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            fVarArr[i7] = new f(bVar, cVar);
        }
        this.f68324j = fVarArr;
    }

    public final void setButtonY(float f2) {
        this.f68325k = f2;
    }

    public final void setSnowCollectionView(SnowCollectionView snowCollectionView) {
        this.f68326l = snowCollectionView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnowfallView(Context context) {
        super(context);
        context.getClass();
        this.f68316a = 120;
        this.b = 245;
        this.f68317c = AnalyticsEvent.EVENT_TYPE_LIMIT;
        this.f68318d = 15;
        this.f68319e = a(3);
        this.f68320f = a(8);
        this.f68321g = 5;
        this.f68322h = 8;
        setLayerType(1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnowfallView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
        this.f68316a = 120;
        this.b = 245;
        this.f68317c = AnalyticsEvent.EVENT_TYPE_LIMIT;
        this.f68318d = 15;
        this.f68319e = a(3);
        this.f68320f = a(8);
        this.f68321g = 5;
        this.f68322h = 8;
        setLayerType(1, null);
    }
}
