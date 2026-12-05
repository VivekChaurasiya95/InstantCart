package com.moengage.core.internal.storage;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24593a;
    public final /* synthetic */ in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a b;

    public /* synthetic */ e(int i2, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar) {
        this.f24593a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb;
        String str;
        int i2 = this.f24593a;
        String str2 = " saveImageFile() : ";
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = this.b;
        switch (i2) {
            case 0:
                sb = new StringBuilder();
                str = (String) aVar.f73384d;
                str2 = " doesDirectoryExists() : ";
                break;
            case 1:
                sb = new StringBuilder();
                str = (String) aVar.f73384d;
                str2 = " createBaseFolderIfRequired() : Folder exists";
                break;
            case 2:
                sb = new StringBuilder();
                str = (String) aVar.f73384d;
                break;
            case 3:
                sb = new StringBuilder();
                str = (String) aVar.f73384d;
                break;
            default:
                sb = new StringBuilder();
                str = (String) aVar.f73384d;
                str2 = " saveFile() : ";
                break;
        }
        return l.v(sb, str, str2);
    }
}
