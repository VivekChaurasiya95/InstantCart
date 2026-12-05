package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput;

import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.presentation.dinersone.v1.AccessInfo;
import com.swiggy.presentation.dinersone.v1.ScanBox;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.AccessInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.ScanBoxEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/ScanBoxTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/ScanBox;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanBoxEntity;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "containerStyleV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/AccessInfoTransformer;", "accessInfoTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/AccessInfoTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/ScanBox;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanBoxEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/AccessInfoTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScanBoxTransformer implements c {

    @NotNull
    private final AccessInfoTransformer accessInfoTransformer;

    @NotNull
    private final c containerStyleV2Transformer;

    public ScanBoxTransformer(@NotNull c cVar, @NotNull AccessInfoTransformer accessInfoTransformer) {
        cVar.getClass();
        accessInfoTransformer.getClass();
        this.containerStyleV2Transformer = cVar;
        this.accessInfoTransformer = accessInfoTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ScanBoxEntity transform(@NotNull ScanBox t) {
        t.getClass();
        c cVar = this.containerStyleV2Transformer;
        ContainerStyle container_style = t.getContainer_style();
        if (container_style == null) {
            container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        ContainerStyleV2 containerStyleV2 = (ContainerStyleV2) cVar.transform(container_style);
        AccessInfoTransformer accessInfoTransformer = this.accessInfoTransformer;
        AccessInfo camera_access = t.getCamera_access();
        if (camera_access == null) {
            camera_access = new AccessInfo(null, null, null, null, 15, null);
        }
        AccessInfoEntity accessInfoEntityTransform = accessInfoTransformer.transform(camera_access);
        AccessInfoTransformer accessInfoTransformer2 = this.accessInfoTransformer;
        AccessInfo camera_access_v2 = t.getCamera_access_v2();
        if (camera_access_v2 == null) {
            camera_access_v2 = new AccessInfo(null, null, null, null, 15, null);
        }
        return new ScanBoxEntity(containerStyleV2, accessInfoEntityTransform, accessInfoTransformer2.transform(camera_access_v2));
    }
}
