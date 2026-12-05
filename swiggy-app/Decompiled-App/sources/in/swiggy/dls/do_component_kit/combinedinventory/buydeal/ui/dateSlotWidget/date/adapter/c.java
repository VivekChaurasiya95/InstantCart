package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter;

import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.SlotDateDisplayType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f82627a;

    static {
        int[] iArr = new int[SlotDateDisplayType.values().length];
        try {
            iArr[SlotDateDisplayType.DISPLAY_TYPE_INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SlotDateDisplayType.DISPLAY_TYPE_MONTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f82627a = iArr;
    }
}
