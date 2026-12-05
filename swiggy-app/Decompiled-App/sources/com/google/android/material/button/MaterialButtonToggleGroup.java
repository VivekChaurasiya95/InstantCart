package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.view.x0;
import com.google.android.material.k;
import com.google.android.material.l;
import com.google.android.material.shape.m;
import com.google.android.material.shape.o;
import com.google.android.material.timepicker.TimePickerView;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f21976k = k.Widget_MaterialComponents_MaterialButtonToggleGroup;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21977a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.network.d f21978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f21979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.camera.core.streamsharing.a f21980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer[] f21981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f21984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21985j;

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i2) {
        int i3 = f21976k;
        super(com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        this.f21977a = new ArrayList();
        this.b = new d(this);
        this.f21978c = new com.airbnb.lottie.network.d(this, 29);
        this.f21979d = new LinkedHashSet();
        this.f21980e = new androidx.camera.core.streamsharing.a(this, 5);
        this.f21982g = false;
        TypedArray typedArrayD = com.google.android.material.internal.k.d(getContext(), attributeSet, l.MaterialButtonToggleGroup, i2, i3, new int[0]);
        setSingleSelection(typedArrayD.getBoolean(l.MaterialButtonToggleGroup_singleSelection, false));
        this.f21985j = typedArrayD.getResourceId(l.MaterialButtonToggleGroup_checkedButton, -1);
        this.f21984i = typedArrayD.getBoolean(l.MaterialButtonToggleGroup_selectionRequired, false);
        setChildrenDrawingOrderEnabled(true);
        typedArrayD.recycle();
        WeakHashMap weakHashMap = x0.f10008a;
        setImportantForAccessibility(1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (c(i2)) {
                return i2;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (c(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if ((getChildAt(i3) instanceof MaterialButton) && c(i3)) {
                i2++;
            }
        }
        return i2;
    }

    private void setCheckedId(int i2) {
        this.f21985j = i2;
        b();
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap weakHashMap = x0.f10008a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.f21966e.add(this.b);
        materialButton.setOnPressedChangeListenerInternal(this.f21978c);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i2 = firstVisibleChildIndex + 1; i2 < getChildCount(); i2++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i2);
            int iMin = Math.min(materialButton.getStrokeWidth(), ((MaterialButton) getChildAt(i2 - 1)).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = materialButton.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(-iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -iMin;
                layoutParams2.setMarginStart(0);
            }
            materialButton.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            layoutParams3.setMarginEnd(0);
            layoutParams3.setMarginStart(0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            LogInstrumentation.e("MaterialButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i2, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.n) {
            d(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        o shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f21977a.add(new e(shapeAppearanceModel.f22342e, shapeAppearanceModel.f22345h, shapeAppearanceModel.f22343f, shapeAppearanceModel.f22344g));
        x0.o(materialButton, new androidx.viewpager.widget.e(this, 2));
    }

    public final void b() {
        Iterator it = this.f21979d.iterator();
        while (it.hasNext()) {
            TimePickerView timePickerView = ((com.google.android.material.timepicker.c) it.next()).f22561a;
        }
    }

    public final boolean c(int i2) {
        return getChildAt(i2).getVisibility() != 8;
    }

    public final boolean d(int i2, boolean z) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f21984i && checkedButtonIds.isEmpty()) {
            View viewFindViewById = findViewById(i2);
            if (viewFindViewById instanceof MaterialButton) {
                this.f21982g = true;
                ((MaterialButton) viewFindViewById).setChecked(true);
                this.f21982g = false;
            }
            this.f21985j = i2;
            return false;
        }
        if (z && this.f21983h) {
            checkedButtonIds.remove(Integer.valueOf(i2));
            Iterator<Integer> it = checkedButtonIds.iterator();
            while (it.hasNext()) {
                View viewFindViewById2 = findViewById(it.next().intValue());
                if (viewFindViewById2 instanceof MaterialButton) {
                    this.f21982g = true;
                    ((MaterialButton) viewFindViewById2).setChecked(false);
                    this.f21982g = false;
                }
                b();
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f21980e);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            treeMap.put((MaterialButton) getChildAt(i2), Integer.valueOf(i2));
        }
        this.f21981f = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e() {
        e eVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i2 = 0; i2 < childCount; i2++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i2);
            if (materialButton.getVisibility() != 8) {
                m mVarE = materialButton.getShapeAppearanceModel().e();
                e eVar2 = (e) this.f21977a.get(i2);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z = getOrientation() == 0;
                    com.google.android.material.shape.a aVar = e.f21999e;
                    if (i2 == firstVisibleChildIndex) {
                        eVar = z ? com.facebook.appevents.c.C(this) ? new e(aVar, aVar, eVar2.b, eVar2.f22001c) : new e(eVar2.f22000a, eVar2.f22002d, aVar, aVar) : new e(eVar2.f22000a, aVar, eVar2.b, aVar);
                    } else if (i2 != lastVisibleChildIndex) {
                        eVar2 = null;
                    } else if (z) {
                        eVar = com.facebook.appevents.c.C(this) ? new e(eVar2.f22000a, eVar2.f22002d, aVar, aVar) : new e(aVar, aVar, eVar2.b, eVar2.f22001c);
                    } else {
                        eVar = new e(aVar, eVar2.f22002d, aVar, eVar2.f22001c);
                    }
                    eVar2 = eVar;
                }
                if (eVar2 == null) {
                    mVarE.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                } else {
                    mVarE.f22330e = eVar2.f22000a;
                    mVarE.f22333h = eVar2.f22002d;
                    mVarE.f22331f = eVar2.b;
                    mVarE.f22332g = eVar2.f22001c;
                }
                materialButton.setShapeAppearanceModel(mVarE.a());
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f21983h) {
            return this.f21985j;
        }
        return -1;
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i2);
            if (materialButton.n) {
                arrayList.add(Integer.valueOf(materialButton.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i2, int i3) {
        Integer[] numArr = this.f21981f;
        if (numArr != null && i3 < numArr.length) {
            return numArr[i3].intValue();
        }
        LogInstrumentation.w("MaterialButtonToggleGroup", "Child order wasn't updated");
        return i3;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        MaterialButton materialButton;
        super.onFinishInflate();
        int i2 = this.f21985j;
        if (i2 == -1 || (materialButton = (MaterialButton) findViewById(i2)) == null) {
            return;
        }
        materialButton.setChecked(true);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) androidx.core.view.accessibility.d.a(1, getVisibleButtonCount(), this.f21983h ? 1 : 2).f9881a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        e();
        a();
        super.onMeasure(i2, i3);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.f21966e.remove(this.b);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f21977a.remove(iIndexOfChild);
        }
        e();
        a();
    }

    public void setSelectionRequired(boolean z) {
        this.f21984i = z;
    }

    public void setSingleSelection(boolean z) {
        if (this.f21983h != z) {
            this.f21983h = z;
            this.f21982g = true;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                MaterialButton materialButton = (MaterialButton) getChildAt(i2);
                materialButton.setChecked(false);
                materialButton.getId();
                b();
            }
            this.f21982g = false;
            setCheckedId(-1);
        }
    }

    public void setSingleSelection(int i2) {
        setSingleSelection(getResources().getBoolean(i2));
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.materialButtonToggleGroupStyle);
    }

    public MaterialButtonToggleGroup(Context context) {
        this(context, null);
    }
}
