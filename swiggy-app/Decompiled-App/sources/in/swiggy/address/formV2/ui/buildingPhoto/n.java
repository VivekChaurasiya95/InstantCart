package in.swiggy.address.formV2.ui.buildingPhoto;

import in.swiggy.address.formV2.statemanagers.buildingPhoto.LoadState;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.UploadState;

/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f28178a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[UploadState.values().length];
        try {
            iArr[UploadState.UPLOADING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[UploadState.FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[UploadState.SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f28178a = iArr;
        int[] iArr2 = new int[LoadState.values().length];
        try {
            iArr2[LoadState.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[LoadState.LOADED.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[LoadState.FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}
