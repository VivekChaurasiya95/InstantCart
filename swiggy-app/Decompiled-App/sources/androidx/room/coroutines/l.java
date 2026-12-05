package androidx.room.coroutines;

import androidx.room.Transactor$SQLiteTransactionType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f11776a;

    static {
        int[] iArr = new int[Transactor$SQLiteTransactionType.values().length];
        try {
            iArr[Transactor$SQLiteTransactionType.DEFERRED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Transactor$SQLiteTransactionType.IMMEDIATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Transactor$SQLiteTransactionType.EXCLUSIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f11776a = iArr;
    }
}
