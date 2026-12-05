package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.core.view.x0;
import com.google.android.material.k;
import com.google.android.material.l;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ChipGroup extends com.google.android.material.internal.c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f22035m = k.Widget_MaterialComponents_ChipGroup;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.databinding.adapters.a f22040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f22041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22043l;

    /* JADX WARN: Illegal instructions before constructor call */
    public ChipGroup(Context context, AttributeSet attributeSet, int i2) {
        int i3 = f22035m;
        Context contextA = com.google.android.material.theme.overlay.a.a(context, attributeSet, i2, i3);
        super(contextA, attributeSet, i2);
        this.f22187c = false;
        TypedArray typedArrayObtainStyledAttributes = contextA.getTheme().obtainStyledAttributes(attributeSet, l.FlowLayout, 0, 0);
        this.f22186a = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.FlowLayout_lineSpacing, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.FlowLayout_itemSpacing, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f22040i = new androidx.databinding.adapters.a(this, 1);
        g gVar = new g(this);
        this.f22041j = gVar;
        this.f22042k = -1;
        this.f22043l = false;
        TypedArray typedArrayD = com.google.android.material.internal.k.d(getContext(), attributeSet, l.ChipGroup, i2, i3, new int[0]);
        int dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(l.ChipGroup_chipSpacing, 0);
        setChipSpacingHorizontal(typedArrayD.getDimensionPixelOffset(l.ChipGroup_chipSpacingHorizontal, dimensionPixelOffset));
        setChipSpacingVertical(typedArrayD.getDimensionPixelOffset(l.ChipGroup_chipSpacingVertical, dimensionPixelOffset));
        setSingleLine(typedArrayD.getBoolean(l.ChipGroup_singleLine, false));
        setSingleSelection(typedArrayD.getBoolean(l.ChipGroup_singleSelection, false));
        setSelectionRequired(typedArrayD.getBoolean(l.ChipGroup_selectionRequired, false));
        int resourceId = typedArrayD.getResourceId(l.ChipGroup_checkedChip, -1);
        if (resourceId != -1) {
            this.f22042k = resourceId;
        }
        typedArrayD.recycle();
        super.setOnHierarchyChangeListener(gVar);
        WeakHashMap weakHashMap = x0.f10008a;
        setImportantForAccessibility(1);
    }

    private int getChipCount() {
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) instanceof Chip) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedId(int i2) {
        this.f22042k = i2;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof Chip) {
            Chip chip = (Chip) view;
            if (chip.isChecked()) {
                int i3 = this.f22042k;
                if (i3 != -1 && this.f22038g) {
                    c(i3, false);
                }
                setCheckedId(chip.getId());
            }
        }
        super.addView(view, i2, layoutParams);
    }

    public final void b(int i2) {
        int i3 = this.f22042k;
        if (i2 == i3) {
            return;
        }
        if (i3 != -1 && this.f22038g) {
            c(i3, false);
        }
        if (i2 != -1) {
            c(i2, true);
        }
        setCheckedId(i2);
    }

    public final void c(int i2, boolean z) {
        View viewFindViewById = findViewById(i2);
        if (viewFindViewById instanceof Chip) {
            this.f22043l = true;
            ((Chip) viewFindViewById).setChecked(z);
            this.f22043l = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        if (this.f22038g) {
            return this.f22042k;
        }
        return -1;
    }

    @NonNull
    public List<Integer> getCheckedChipIds() {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt instanceof Chip) && ((Chip) childAt).isChecked()) {
                arrayList.add(Integer.valueOf(childAt.getId()));
                if (this.f22038g) {
                    break;
                }
            }
        }
        return arrayList;
    }

    public int getChipSpacingHorizontal() {
        return this.f22036e;
    }

    public int getChipSpacingVertical() {
        return this.f22037f;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i2 = this.f22042k;
        if (i2 != -1) {
            c(i2, true);
            setCheckedId(this.f22042k);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) androidx.core.view.accessibility.d.a(getRowCount(), this.f22187c ? getChipCount() : -1, this.f22038g ? 1 : 2).f9881a);
    }

    public void setChipSpacing(int i2) {
        setChipSpacingHorizontal(i2);
        setChipSpacingVertical(i2);
    }

    public void setChipSpacingHorizontal(int i2) {
        if (this.f22036e != i2) {
            this.f22036e = i2;
            setItemSpacing(i2);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i2) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i2));
    }

    public void setChipSpacingResource(int i2) {
        setChipSpacing(getResources().getDimensionPixelOffset(i2));
    }

    public void setChipSpacingVertical(int i2) {
        if (this.f22037f != i2) {
            this.f22037f = i2;
            setLineSpacing(i2);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i2) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i2));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i2) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    public void setOnCheckedChangeListener(f fVar) {
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f22041j.f22046a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z) {
        this.f22039h = z;
    }

    @Deprecated
    public void setShowDividerHorizontal(int i2) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i2) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void setSingleLine(int i2) {
        setSingleLine(getResources().getBoolean(i2));
    }

    public void setSingleSelection(boolean z) {
        if (this.f22038g != z) {
            this.f22038g = z;
            this.f22043l = true;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof Chip) {
                    ((Chip) childAt).setChecked(false);
                }
            }
            this.f22043l = false;
            setCheckedId(-1);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    @Override // com.google.android.material.internal.c
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
    }

    public void setSingleSelection(int i2) {
        setSingleSelection(getResources().getBoolean(i2));
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.b.chipGroupStyle);
    }

    public ChipGroup(Context context) {
        this(context, null);
    }
}
