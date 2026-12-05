package in.swiggy.android.commonsui.view.storyView.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.foundation.gestures.k0;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.commonsui.ui.j;
import in.swiggy.android.commonsui.ui.l;
import in.swiggy.android.commonsui.ui.p;
import in.swiggy.android.commonsui.view.storyView.BrandPagesView;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class StoriesProgressView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout.LayoutParams f32966a;
    public final LinearLayout.LayoutParams b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f32967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f32970f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f32966a = new LinearLayout.LayoutParams(0, -2, 1.0f);
        this.b = new LinearLayout.LayoutParams(15, -2);
        this.f32967c = new ArrayList();
        this.f32968d = -1;
        this.f32969e = -1;
        setOrientation(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.StoriesProgressView);
        typedArrayObtainStyledAttributes.getClass();
        this.f32968d = typedArrayObtainStyledAttributes.getInt(p.StoriesProgressView_progressCount, 0);
        typedArrayObtainStyledAttributes.recycle();
        a();
    }

    public final void a() {
        ArrayList arrayList = this.f32967c;
        arrayList.clear();
        removeAllViews();
        int i2 = this.f32968d;
        int i3 = 0;
        while (i3 < i2) {
            Context context = getContext();
            context.getClass();
            c cVar = new c(context, null, 0);
            cVar.f32975d = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
            LayoutInflater.from(context).inflate(l.pausable_progress, cVar);
            cVar.f32973a = cVar.findViewById(j.front_progress);
            cVar.b = cVar.findViewById(j.max_progress);
            cVar.setLayoutParams(this.f32966a);
            arrayList.add(cVar);
            addView(cVar);
            i3++;
            if (i3 < this.f32968d) {
                View view = new View(getContext());
                view.setLayoutParams(this.b);
                addView(view);
            }
        }
    }

    public final void b() {
        if (c(null)) {
            b bVar = ((c) this.f32967c.get(this.f32969e)).f32974c;
            if (bVar != null) {
                bVar.f32972c = false;
                return;
            }
            return;
        }
        d dVar = this.f32970f;
        if (dVar != null) {
            BrandPagesView brandPagesView = (BrandPagesView) dVar;
            if (brandPagesView.b.isEmpty()) {
                return;
            }
            brandPagesView.x(BrandPagesView.BrandPagesStates.PLAY_ANIMATION);
        }
    }

    public final boolean c(Integer num) {
        int iIntValue = this.f32969e;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return iIntValue >= 0 && iIntValue < this.f32967c.size();
    }

    public final void d(int i2) {
        if (c(Integer.valueOf(i2))) {
            for (int i3 = 0; i3 < i2; i3++) {
                c cVar = (c) this.f32967c.get(i3);
                View view = cVar.b;
                if (view != null) {
                    view.setBackgroundResource(h.rounded_background_white_progress);
                }
                if (view != null) {
                    view.setVisibility(0);
                }
                b bVar = cVar.f32974c;
                if (bVar != null) {
                    bVar.setAnimationListener(null);
                    b bVar2 = cVar.f32974c;
                    if (bVar2 != null) {
                        bVar2.cancel();
                    }
                }
            }
            this.f32969e = i2;
        }
    }

    public final long getStoryPauseTime() {
        if (c(null)) {
            return ((c) this.f32967c.get(this.f32969e)).getProgress();
        }
        return 0L;
    }

    public final void setComplete(boolean z) {
    }

    public final void setStoriesCount(int i2) {
        this.f32968d = i2;
        a();
    }

    public final void setStoriesCountWithDurations(@NotNull ArrayList<Long> arrayList) {
        arrayList.getClass();
        this.f32968d = arrayList.size();
        a();
        ArrayList arrayList2 = this.f32967c;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = (c) arrayList2.get(i2);
            Long l2 = arrayList.get(i2);
            l2.getClass();
            cVar.setDuration(l2.longValue());
            ((c) arrayList2.get(i2)).setCallback(new k0(this, i2, 13));
        }
    }

    public final void setStoriesListener(d dVar) {
        this.f32970f = dVar;
    }

    public final void setStoryDuration(long j2) {
        ArrayList arrayList = this.f32967c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((c) arrayList.get(i2)).setDuration(j2);
            ((c) arrayList.get(i2)).setCallback(new k0(this, i2, 13));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StoriesProgressView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ StoriesProgressView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoriesProgressView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f32966a = new LinearLayout.LayoutParams(0, -2, 1.0f);
        this.b = new LinearLayout.LayoutParams(15, -2);
        this.f32967c = new ArrayList();
        this.f32968d = -1;
        this.f32969e = -1;
        setOrientation(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.StoriesProgressView);
        typedArrayObtainStyledAttributes.getClass();
        this.f32968d = typedArrayObtainStyledAttributes.getInt(p.StoriesProgressView_progressCount, 0);
        typedArrayObtainStyledAttributes.recycle();
        a();
    }
}
