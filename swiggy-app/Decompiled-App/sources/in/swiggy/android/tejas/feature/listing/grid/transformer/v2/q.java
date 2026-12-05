package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridGyroConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GyroScopeStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GyroScopeStyle gyroScopeStyle;
        Layout.GyroConfig gyroConfig = (Layout.GyroConfig) obj;
        gyroConfig.getClass();
        if (Intrinsics.e(gyroConfig, new Layout.GyroConfig(false, null, 0, null, null, 31, null))) {
            return null;
        }
        boolean is_gyro_enabled = gyroConfig.getIs_gyro_enabled();
        List<String> stokes_gradient_config_list = gyroConfig.getStokes_gradient_config_list();
        int gyroscope_angle = gyroConfig.getGyroscope_angle();
        Layout.GyroScopeStyle gyro_scope_style = gyroConfig.getGyro_scope_style();
        if (Intrinsics.e(gyro_scope_style, Layout.GyroScopeStyle.GYRO_SCOPE_STYLE_HORIZONTAL.INSTANCE)) {
            gyroScopeStyle = GyroScopeStyle.GYRO_SCOPE_STYLE_HORIZONTAL;
        } else if (Intrinsics.e(gyro_scope_style, Layout.GyroScopeStyle.GYRO_SCOPE_STYLE_VERTICAL.INSTANCE)) {
            gyroScopeStyle = GyroScopeStyle.GYRO_SCOPE_STYLE_VERTICAL;
        } else {
            gyroScopeStyle = Intrinsics.e(gyro_scope_style, Layout.GyroScopeStyle.GYRO_SCOPE_STYLE_BOTH.INSTANCE) ? GyroScopeStyle.GYRO_SCOPE_STYLE_BOTH : GyroScopeStyle.GYRO_SCOPE_STYLE_INVALID;
        }
        return new GridGyroConfig(is_gyro_enabled, stokes_gradient_config_list, gyroscope_angle, gyroScopeStyle);
    }
}
