package in.swiggy.address.formV2.ui.buildingPhoto;

import android.net.Uri;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.LoadState;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.UploadState;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28143a;
    public final /* synthetic */ in.swiggy.address.formV2.actionHandler.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.formV2.statemanagers.buildingPhoto.c f28144c;

    public /* synthetic */ a(in.swiggy.address.formV2.actionHandler.b bVar, in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar, int i2) {
        this.f28143a = i2;
        this.b = bVar;
        this.f28144c = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f28143a;
        in.swiggy.address.formV2.actionHandler.b bVar = this.b;
        in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar = this.f28144c;
        switch (i2) {
            case 0:
                bVar.getClass();
                in.swiggy.address.formV2.m mVar = bVar.f27832a;
                mVar.getClass();
                in.swiggy.address.formV2.analytics.b bVar2 = mVar.f27868i;
                bVar2.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar2, "click-delete-photo", null, null, 14);
                in.swiggy.address.formV2.analytics.b.j(bVar2, "impression-delete-popup", null, null, 14);
                in.swiggy.address.formV2.statemanagers.buildingPhoto.g gVar = mVar.f27866g;
                gVar.getClass();
                q0 q0Var = gVar.r;
                q0Var.getClass();
                q0Var.l(null, cVar);
                break;
            case 1:
                bVar.b(cVar);
                break;
            case 2:
                if (cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.a) {
                    Uri uri = ((in.swiggy.address.formV2.statemanagers.buildingPhoto.a) cVar).f27929a;
                    bVar.getClass();
                    in.swiggy.address.formV2.m mVar2 = bVar.f27832a;
                    mVar2.getClass();
                    in.swiggy.address.formV2.analytics.b bVar3 = mVar2.f27868i;
                    bVar3.getClass();
                    in.swiggy.address.formV2.analytics.b.i(bVar3, "click-retry-image", null, null, 14);
                    in.swiggy.address.formV2.statemanagers.buildingPhoto.g gVar2 = mVar2.f27866g;
                    gVar2.getClass();
                    gVar2.N3(uri, UploadState.UPLOADING, null);
                    String path = uri.getPath();
                    path.getClass();
                    gVar2.L3(uri, new File(path));
                }
                break;
            default:
                if (cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.b) {
                    String str = ((in.swiggy.address.formV2.statemanagers.buildingPhoto.b) cVar).f27931a;
                    bVar.getClass();
                    in.swiggy.address.formV2.m mVar3 = bVar.f27832a;
                    mVar3.getClass();
                    in.swiggy.address.formV2.analytics.b bVar4 = mVar3.f27868i;
                    bVar4.getClass();
                    in.swiggy.address.formV2.analytics.b.i(bVar4, "click-retry-image", null, null, 14);
                    in.swiggy.address.formV2.statemanagers.buildingPhoto.g gVar3 = mVar3.f27866g;
                    gVar3.getClass();
                    gVar3.O3(str, LoadState.LOADING, null);
                    gVar3.K3(str);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar, in.swiggy.address.formV2.actionHandler.b bVar, int i2) {
        this.f28143a = i2;
        this.f28144c = cVar;
        this.b = bVar;
    }
}
