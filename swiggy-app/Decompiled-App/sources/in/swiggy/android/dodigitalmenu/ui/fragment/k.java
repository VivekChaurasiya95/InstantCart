package in.swiggy.android.dodigitalmenu.ui.fragment;

import in.swiggy.android.dodigitalmenu.manager.DigitalMenuAction$TablePinAction$PinState;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f46200a;

    static {
        int[] iArr = new int[DigitalMenuAction$TablePinAction$PinState.values().length];
        try {
            iArr[DigitalMenuAction$TablePinAction$PinState.SHOW_PIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DigitalMenuAction$TablePinAction$PinState.ENTER_PIN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f46200a = iArr;
    }
}
