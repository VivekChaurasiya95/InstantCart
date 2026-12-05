package in.swiggy.android.commonsui.bindingadapters;

import in.swiggy.android.commonsui.view.storyView.model.BrandPagesState;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f32193a;

    static {
        int[] iArr = new int[BrandPagesState.values().length];
        try {
            iArr[BrandPagesState.PAUSE_STORY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BrandPagesState.RESUME_STORY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BrandPagesState.NEXT_STORY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[BrandPagesState.PREVIOUS_STORY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f32193a = iArr;
    }
}
