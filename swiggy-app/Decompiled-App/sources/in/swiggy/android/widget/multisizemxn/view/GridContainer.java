package in.swiggy.android.widget.multisizemxn.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.databinding.g;
import androidx.databinding.h;
import androidx.databinding.z;
import com.payu.threedsui.constants.UIConstant;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.container.model.AnimationType;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB!\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/widget/multisizemxn/view/GridContainer;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/android/widget/multisizemxn/view/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lin/swiggy/android/widget/multisizemxn/view/a;", "newAdapter", "", "setAdapter", "(Lin/swiggy/android/widget/multisizemxn/view/a;)V", "getDataModel", "()Lin/swiggy/android/widget/multisizemxn/view/e;", "model", "setDataModel", "(Lin/swiggy/android/widget/multisizemxn/view/e;)V", "widget-multisize-mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f75994a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f75995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dochatbot.databinding.b f75996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f75997e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.f75995c = -1L;
        this.f75996d = new in.swiggy.android.dochatbot.databinding.b(this, 24);
        this.f75997e = new ArrayList();
        removeAllViews();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        e eVar = this.f75994a;
        setMeasuredDimension(eVar != null ? (int) eVar.f76007a : 0, eVar != null ? (int) eVar.b : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [int] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.view.View, android.view.ViewGroup, in.swiggy.android.widget.multisizemxn.view.GridContainer] */
    public final void setAdapter(a newAdapter) {
        String name;
        int i2;
        a aVar = this.b;
        boolean z = false;
        boolean z2 = aVar != newAdapter;
        boolean z3 = (newAdapter == null || this.f75995c == ((d) newAdapter).f76005e) ? false : true;
        if (z2 || z3) {
            g gVar = null;
            if (z2) {
                if (aVar != null) {
                    ((d) aVar).f76004d = null;
                }
                this.b = newAdapter;
                if (newAdapter != null) {
                    in.swiggy.android.dochatbot.databinding.b bVar = this.f75996d;
                    bVar.getClass();
                    ((d) newAdapter).f76004d = bVar;
                }
            }
            ArrayList arrayList = this.f75997e;
            if (newAdapter == null) {
                removeAllViews();
                arrayList.clear();
                this.f75995c = -1L;
                return;
            }
            a aVar2 = this.b;
            if (aVar2 == null) {
                return;
            }
            removeAllViews();
            arrayList.clear();
            d dVar = (d) aVar2;
            int size = dVar.f76002a.size();
            int i3 = 0;
            while (i3 < size) {
                arrayList.add(Boolean.FALSE);
                b bVar2 = (b) dVar.f76002a.get(i3);
                HashMap map = dVar.b;
                f fVarK2 = bVar2.k2();
                float f2 = fVarK2.f76012d;
                float f3 = fVarK2.b;
                float f4 = fVarK2.f76011c;
                float f5 = fVarK2.f76010a;
                float f6 = f2 + f5;
                e eVar = this.f75994a;
                if (eVar != null) {
                    eVar.f76007a = Math.max(eVar.f76007a, f6);
                }
                float f7 = f4 + f3;
                e eVar2 = this.f75994a;
                if (eVar2 != null) {
                    eVar2.b = Math.max(eVar2.b, f7);
                }
                FrameLayout frameLayout = new FrameLayout(getContext());
                in.swiggy.android.mvvm.recyclerview.adapter.a aVar3 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(((b) dVar.f76002a.get(i3)).getClass());
                z zVarD = h.d(LayoutInflater.from(frameLayout.getContext()), aVar3 != null ? aVar3.b : z, frameLayout, z, gVar);
                if (zVarD != null) {
                    View view = zVarD.f10142e;
                    b bVar3 = (b) dVar.f76002a.get(i3);
                    in.swiggy.android.mvvm.recyclerview.adapter.a aVar4 = (in.swiggy.android.mvvm.recyclerview.adapter.a) map.get(bVar3.getClass());
                    if (aVar4 != null) {
                        i2 = aVar4.f57892a;
                    } else {
                        if (d.class.isAnonymousClass()) {
                            name = d.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        } else {
                            name = d.class.getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        }
                        w.l(name, new Exception("StaggeredGridContainerAdapter" + q.a(bVar3.getClass())));
                        i2 = 0;
                    }
                    view.setOnClickListener(new c(bVar3, zVarD, dVar, i3));
                    zVarD.N(i2, bVar3);
                    bVar3.init();
                    zVarD.j();
                    frameLayout.addView(view);
                } else {
                    arrayList = arrayList;
                    size = size;
                }
                frameLayout.setX(fVarK2.f76012d);
                frameLayout.setY(f4);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams((int) f5, (int) f3));
                addView(frameLayout);
                if (dVar.f76003c == AnimationType.ANIMATION_TYPE_ENTRY_PUSH_UP) {
                    float y = frameLayout.getY();
                    frameLayout.setTranslationY(getResources().getDisplayMetrics().heightPixels);
                    frameLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    frameLayout.animate().setDuration(UIConstant.DOUBLE_CLICK_TIME_INTERVAL).setStartDelay(((long) i3) * 120).alpha(1.0f).translationY(y).setInterpolator(new DecelerateInterpolator(2.0f)).start();
                }
                i3++;
                size = size;
                arrayList = arrayList;
                z = false;
                gVar = null;
            }
            this.f75995c = dVar.f76005e;
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public e m344getDataModel() {
        return this.f75994a;
    }

    public void setDataModel(@NotNull e model) {
        model.getClass();
        this.f75994a = model;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridContainer(Context context) {
        super(context);
        context.getClass();
        this.f75995c = -1L;
        this.f75996d = new in.swiggy.android.dochatbot.databinding.b(this, 24);
        this.f75997e = new ArrayList();
        removeAllViews();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridContainer(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
        this.f75995c = -1L;
        this.f75996d = new in.swiggy.android.dochatbot.databinding.b(this, 24);
        this.f75997e = new ArrayList();
        removeAllViews();
    }
}
