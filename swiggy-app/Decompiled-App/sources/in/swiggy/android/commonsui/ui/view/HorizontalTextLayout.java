package in.swiggy.android.commonsui.ui.view;

import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.video.s;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class HorizontalTextLayout extends LinearLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f32462h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f32463a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f32464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f32466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f32468g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalTextLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f32463a = new Handler(Looper.getMainLooper());
        this.b = new ArrayList();
        this.f32466e = new ArrayList();
        setOrientation(0);
        setGravity(1);
        setClipChildren(false);
        setClipToPadding(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(final int i2) {
        final j jVar = this.f32464c;
        if (jVar == null || this.f32467f) {
            return;
        }
        if (this.f32468g) {
            b();
            return;
        }
        String str = (String) CollectionsKt.W(i2, jVar.f32505a);
        if (str == null) {
            return;
        }
        int i3 = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{" "}, false, 0, 6, null);
        final ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            int i4 = i3 + 1;
            AttributeSet attributeSet = null;
            Object[] objArr = 0;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            Context context = getContext();
            context.getClass();
            DlsTextView dlsTextView = new DlsTextView(context, attributeSet, 2, objArr == true ? 1 : 0);
            dlsTextView.setText((String) obj);
            TextColor textColor = jVar.b;
            if (textColor != null) {
                dlsTextView.setTextColor(textColor);
            }
            TextStyleV2 textStyleV2 = jVar.f32506c;
            if (textStyleV2 != null) {
                dlsTextView.setTextStyleV2(textStyleV2);
            }
            dlsTextView.setVisibility(4);
            dlsTextView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            dlsTextView.setTranslationY(getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.ai_search_text_translation_y_in));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginEnd(getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.ai_search_text_spacing));
            dlsTextView.setLayoutParams(layoutParams);
            addView(dlsTextView);
            arrayList.add(dlsTextView);
            i3 = i4;
        }
        this.b = new ArrayList(arrayList);
        j jVar2 = this.f32464c;
        final long j2 = (jVar2 != null ? jVar2.f32507d : 3000L) - 800;
        long j3 = jVar2 != null ? jVar2.f32508e : 0L;
        final long j4 = jVar2 != null ? 1000L : 0L;
        this.f32463a.postDelayed(new Runnable() { // from class: in.swiggy.android.commonsui.ui.view.k
            @Override // java.lang.Runnable
            public final void run() {
                HorizontalTextLayout horizontalTextLayout = this.f32509a;
                if (horizontalTextLayout.f32467f) {
                    return;
                }
                l lVar = new l(horizontalTextLayout, j2, j4, i2, jVar);
                Handler handler = horizontalTextLayout.f32463a;
                ArrayList arrayList2 = arrayList;
                int size = arrayList2.size();
                long jMin = Math.min(300L, 500L);
                long j5 = 0;
                if (size > 1) {
                    long j6 = 500 - jMin;
                    if (j6 > 0) {
                        j5 = j6 / ((long) (size - 1));
                    }
                }
                int i5 = 0;
                for (Object obj2 : arrayList2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        a0.p();
                        throw null;
                    }
                    long j7 = jMin;
                    HorizontalTextLayout horizontalTextLayout2 = horizontalTextLayout;
                    handler.postDelayed(new s(j7, horizontalTextLayout2, (DlsTextView) obj2, 3), ((long) i5) * j5);
                    horizontalTextLayout = horizontalTextLayout2;
                    jMin = j7;
                    i5 = i6;
                }
                handler.postDelayed(new in.swiggy.android.commonsui.bindingadapters.b(4, horizontalTextLayout, lVar), 500L);
            }
        }, j3);
    }

    public final void b() {
        String name;
        this.f32464c = null;
        this.f32463a.removeCallbacksAndMessages(null);
        ArrayList arrayList = this.f32466e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Animator) it.next()).cancel();
            } catch (Exception e2) {
                if (HorizontalTextLayout.class.isAnonymousClass()) {
                    name = HorizontalTextLayout.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = "HorizontalTextLayout";
                }
                w.l(name, e2);
            }
        }
        arrayList.clear();
        removeAllViews();
        this.b.clear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f32467f = false;
        if (this.f32464c == null || getChildCount() != 0) {
            return;
        }
        a(this.f32465d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f32467f = true;
        b();
    }

    public final void setTextData(j jVar) {
        if (this.f32464c != null && jVar == null) {
            this.f32468g = true;
            return;
        }
        b();
        if (jVar == null || jVar.f32505a.isEmpty()) {
            removeAllViews();
            this.f32464c = null;
            return;
        }
        this.f32468g = false;
        this.f32464c = jVar;
        this.f32465d = 0;
        if (this.f32467f) {
            return;
        }
        a(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorizontalTextLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorizontalTextLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ HorizontalTextLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
