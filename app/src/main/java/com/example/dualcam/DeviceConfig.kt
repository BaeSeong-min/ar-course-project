package com.example.dualcam

/**
 * 사용하는 갤럭시 기기에 맞게 실측해서 수정하세요. 단위는 모두 미터(m)입니다.
 * (가로 모드 기준)
 */
object DeviceConfig {
    /** 화면 가로 길이 (실제 보이는 디스플레이 영역) */
    var displayWidthM = 0.165f
    /** 화면 세로 길이 */
    var displayHeightM = 0.075f
    /**
     * 카메라 오프셋은 "기기를 반시계 방향으로 90° 돌려 가로로 든 상태(ROTATION_90, 폰 윗면이 왼쪽)"
     * 기준입니다. 좌표계: 화면 중심 원점, 오른쪽 +x, 위 +y.
     * 세로 기준 (px, py) → 가로 (-py, px). 기기에 맞게 실측 필요 [확인 필요]
     */
    /** 전면 카메라: 세로 기준 (0, +0.035) → 가로(반시계)에서는 화면 왼쪽 */
    var frontCamOffsetXM = -0.035f
    var frontCamOffsetYM = 0f
    /** 후면 카메라: 세로 기준 (-0.022, +0.042) → 가로(반시계)에서는 왼쪽 아래 */
    var backCamOffsetXM = -0.042f
    var backCamOffsetYM = -0.022f
    /** 평균 동공간 거리. 참가자별 실측값이 있다면 교체하세요. */
    var ipdM = 0.063f
    /** 실험 환경에서 배경(벽)까지의 거리 */
    var backgroundDistanceM = 2f
}
