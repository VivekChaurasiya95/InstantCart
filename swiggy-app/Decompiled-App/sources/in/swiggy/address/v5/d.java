package in.swiggy.address.v5;

import in.swiggy.address.v5.data.AddressComponentType;
import in.swiggy.android.addresskit.models.EntryType;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28970a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[EntryType.values().length];
        try {
            iArr[EntryType.EDIT_ADDRESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EntryType.ADD_ADDRESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EntryType.SELECT_ADDRESS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EntryType.MODIFY_ADDRESS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f28970a = iArr;
        int[] iArr2 = new int[AddressComponentType.values().length];
        try {
            iArr2[AddressComponentType.PERMISSION_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[AddressComponentType.INFO_CARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}
