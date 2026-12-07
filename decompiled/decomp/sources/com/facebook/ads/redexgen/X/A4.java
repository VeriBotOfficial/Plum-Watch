package com.facebook.ads.redexgen.X;

import android.view.Surface;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public interface A4 {
    void onAudioSessionId(A3 a3, int r2);

    void onAudioUnderrun(A3 a3, int r2, long j, long j2);

    void onDecoderDisabled(A3 a3, int r2, C0252Au c0252Au);

    void onDecoderEnabled(A3 a3, int r2, C0252Au c0252Au);

    void onDecoderInitialized(A3 a3, int r2, String str, long j);

    void onDecoderInputFormatChanged(A3 a3, int r2, Format format);

    void onDownstreamFormatChanged(A3 a3, C0324El c0324El);

    void onDrmKeysLoaded(A3 a3);

    void onDrmKeysRemoved(A3 a3);

    void onDrmKeysRestored(A3 a3);

    void onDrmSessionManagerError(A3 a3, Exception exc);

    void onDroppedVideoFrames(A3 a3, int r2, long j);

    void onLoadError(A3 a3, C0323Ek c0323Ek, C0324El c0324El, IOException iOException, boolean z);

    void onLoadingChanged(A3 a3, boolean z);

    void onMediaPeriodCreated(A3 a3);

    void onMediaPeriodReleased(A3 a3);

    void onMetadata(A3 a3, Metadata metadata);

    void onPlaybackParametersChanged(A3 a3, C02149f c02149f);

    void onPlayerError(A3 a3, C9K c9k);

    void onPlayerStateChanged(A3 a3, boolean z, int r3);

    void onPositionDiscontinuity(A3 a3, int r2);

    void onReadingStarted(A3 a3);

    void onRenderedFirstFrame(A3 a3, Surface surface);

    void onSeekProcessed(A3 a3);

    void onSeekStarted(A3 a3);

    void onTimelineChanged(A3 a3, int r2);

    void onTracksChanged(A3 a3, TrackGroupArray trackGroupArray, GP gp);

    void onVideoSizeChanged(A3 a3, int r2, int r3, int r4, float f);
}
