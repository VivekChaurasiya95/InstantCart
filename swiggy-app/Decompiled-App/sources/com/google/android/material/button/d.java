package com.google.android.material.button;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialButtonToggleGroup f21998a;

    public d(MaterialButtonToggleGroup materialButtonToggleGroup) {
        this.f21998a = materialButtonToggleGroup;
    }

    public final void a(MaterialButton materialButton, boolean z) {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f21998a;
        if (materialButtonToggleGroup.f21982g) {
            return;
        }
        if (materialButtonToggleGroup.f21983h) {
            materialButtonToggleGroup.f21985j = z ? materialButton.getId() : -1;
        }
        if (materialButtonToggleGroup.d(materialButton.getId(), z)) {
            materialButton.getId();
            materialButtonToggleGroup.b();
        }
        materialButtonToggleGroup.invalidate();
    }
}
