---
marp: true
theme: azusa3
size: 16:9
paginate: true
class:
  - invert
  - center
title: せめて、ネイティブらしく
author: RyuNen344
date: 2025-11-01
description: Kotlin Fest 2025
---
# せめて、ネイティブらしく

<!-- せめて、ネイティブらしく - マルチプラットフォームと撤退戦略と題してRyuNen344が発表させていただきます -->

---
# About Me

- Bunjiro Miyoshi (id: RyuNen344)
- モバイルアプリエンジニア
- Kodeeくんのキーホルダー、可愛かったので4つ買ってしまった
- Kodeeくん見かけたらぜひ #KodeeEverywhere のハッシュタグをつけて呟きを！

<!-- はじめに自己紹介をさせてください -->
<!-- Bunjiro Miyoshiといいます -->
<!-- GitHubなどはRyuNen344というIDでやっています -->
<!-- 最近Kodeeくんのぬいぐるみのキーホルダーバージョンが発売されたのですが、ついつい4つほど買ってしまいました -->
<!-- 普段の自己紹介はだいたいこのぐらいしか喋らないのですが今日はもう少し自己紹介を続けさせてください -->

---
# About Me

- KMPとの出会いはDroidKaigi 2020のアプリ
- KMPを始めとするマルチプラットフォームを使ったアプリを2021年からプロダクションで運用
- 受託 ~ 自社サービスでの開発経験あり

<!-- KMPはDroidKaigi 2020で出会い、2021年から本番運用しています -->
<!-- 小〜中規模の継続改善が得意です-->
<!-- 今日はこんなバックグラウンドの人間がKMPについて話している、と思っていただければ幸いです -->

---
# About Me

- Kotlin/Nativeはリスクヘッジが効く選択肢でいいぞ、という話をします
- ただし**技術選定に銀の弾丸はない**
- 事業フェーズ、チーム体制、習熟度など様々な変数を考慮して決定すべき
- Kotlin/Native以外の選択肢を否定する意図はない
- KMPやCMPを導入検討する際にKotlin/Nativeが選択肢にある場合、どれぐらい無難な選択肢足り得るのかという観点で参考になればハッピー

<!-- セッション中、Kotlin/Nativeはリスクヘッジが効く選択肢としてとてもいいぞという話をします -->
<!-- ただし技術選定に銀の弾丸はありません -->
<!-- 技術選定は事業フェーズ、チーム体制、習熟度など様々な変数を考慮して決定すべき事項です -->
<!-- ビジネス、技術的に抱えている問題をKotlin/Nativeであれば必ず解決できる、というわけではありません -->
<!-- 本セッションを通してKMPやCMPの導入検討をする際に、Kotlin/Nativeであればどれぐらいリスクヘッジできるのかという観点を参考にしていただければ幸いです -->

---
# Introduction

- ネイティブらしさ
- 撤退戦

<!-- 主語が大きいセッションタイトルになっているので定義を揃えてから進めます -->

---
# ネイティブらしさ

- **ネイティブらしさ**とは何か？

<!-- ネイティブらしさとはなんでしょうか？ -->
<!-- android/iOSのPlatform APIを直接呼び出しているかどうかでしょうか？ -->
<!-- 自分もよくこの基準でネイティブアプリか否かという話をしてしまうのですが -->
<!-- パーフェクトという回答ではなさそうです -->
<!-- どの技術を使っているとしても最終的にはOS/CPUが理解できる命令を動かしているはずです -->
<!-- 独自レンダリングエンジンを積んでいるとしても、モバイルではVulkanやMetal、もしくはOpenGLを使って描画しているはずです -->
<!-- 私が1ユーザーとして何にネイティブらしさを感じるかという点で改めて考え直してみます -->

---
# ネイティブらしさ

- **ネイティブらしさ**とは何か？

1. FPS
  - Scrolling
  - Animation
  - FHD/60FPS
2. アンチエイリアス
  - テキストレンダリング
  - Emoji
  - shapes
3. プラットフォーム固有のUIコンポーネント/UXパターン
  - navigation
  - fling gestures
  - swipe
  - back button
  - pinch in/out

<!-- 私がネイティブらしさを感じるポイントは大きく3つあります -->
<!-- 1つ目はFPSです -->
<!-- 私たちが普段使っている、所謂スマートフォンが登場してから15年以上が経ちました -->
<!-- 15年の間にハードウェアの進化も合わさり、Full HDかつ60FPSでの描画というのは最低ラインの要件となっています -->
<!-- スクロールやアニメーションがカクつくとスグに違和感を抱きます -->

---
# ネイティブらしさ

- **ネイティブらしさ**とは何か？

1. FPS
  - scrolling
  - animation
  - FHD/60FPS
2. アンチエイリアス
  - テキストレンダリング
  - Emoji
  - shapes
3. プラットフォーム固有のUIコンポーネント/UXパターン
  - navigation
  - fling gestures
  - swipe
  - back button
  - pinch in/out

<!-- 2つ目はアンチエイリアスです -->
<!-- ハードウェアが進化したことで、ソフトウェアもそれに合わせた最適化が求められるようになりました -->
<!-- 特に絵文字やテキストのレンダリングにおいては、アンチエイリアス処理が重要な要素です -->
<!-- ソフトウェアが力を発揮しきれず、ジャギーの目立つ表示になっていると、おやと感じることが多いです -->

---
# ネイティブらしさ

- **ネイティブらしさ**とは何か？

1. FPS
  - Scrolling
  - Animation
  - FHD/60FPS
2. アンチエイリアス
  - テキストレンダリング
  - Emoji
  - Shapes
3. プラットフォーム固有のUIコンポーネント/UXパターン
  - Navigation
  - Drag, swipe, and fling
  - Back button
  - Pinch in/out

<!-- 3つ目はプラットフォーム固有のUIコンポーネント/UXパターンです -->
<!-- 例えば、iOSではナビゲーションバーやタブバー、Androidではボトムナビゲーションやドロワーメニューなど、プラットフォームごとに異なるUIコンポーネントが存在します -->
<!-- これらのコンポーネントは、ユーザーがアプリを操作する際の期待値に大きく影響します -->
<!-- 他にもドラッグやスワイプ、フリングなどプラットフォーム固有のジェスチャーも重要な要素です -->
<!-- プラットフォーム固有のパターンを想定していたところで異なる動きが起こるとおや、と感じることが多いです -->
<!-- 特に私はandroidのバックキーを押下しても閉じないアプリには敏感です -->
<!-- ではこれらの要素を満たす一番簡単なアプローチはなんでしょうか？ -->

---
# ネイティブらしさへの近道

- Use Platform API **directly** without bridge

<!-- 一番簡単なアプローチはブリッジなしでPlatformが用意しているAPIを呼び出すことです -->
<!-- ただし呼び出しているからといってこれらの要素を満たしているわけではないですし、逆も然りです -->
<!-- Platform APIを呼び出さずともこれらの要素を満たすことは可能です -->
<!-- 昨今のアプリ開発におけるマルチプラットフォーム技術はPlatform APIを意識せずに実装できるようにすることを目標としているものも多くあります -->
<!-- Platform APIから遠ざかれば遠ざかるほどネイティブらしさを出すことに課題が発生しやすいという点はどのマルチプラットフォーム技術においても共通といってよいでしょう -->

---
# 撤退戦

- Q. 撤退戦って？
- A.
  - 技術の見直しと変更
  - 未来に向けてより良い選択肢を残す・選択する

<!-- セッションタイトル中に含まれているもう一つの大きなワード、撤退戦です -->
<!-- 本セッション中では撤退戦とは将来の選択肢を残し、痛みを局所化することとします -->
<!-- 撤退戦といっても一括りにできず、局地的なものから大規模なものまで様々な形態があります -->
<!-- どの形態においても多かれ少なかれ困難が伴います -->

---
# 撤退戦は難しい

- サンクコストの呪縛
  - 技術を選定したタイミングでは最適解の判断だったものも時間とともに変化していることを受け入れるハードル
  - 今まで支払った学習コスト・開発コストを無駄にしたくない心理的ハードル
- 現状維持バイアス
  - 既に動いているプログラムに変更を加えることの費用対効果の判断
  - 致命傷に至っているかの判断の難しさ
- ゴール設定の難しさ
  - 新旧技術の共存による認知負荷
  - メンテナンスコストの増加
  - リソースの分散

**フルリプレイスできるのは稀有**
**現実的には局地的な変更（撤退戦）の繰り返し**

<!-- 撤退戦には大きく3つのハードルがあると考えています -->
<!-- 1つ目はサンクコストの呪縛です -->
<!-- 過去の決断、選択は尊いものです -->
<!-- 技術を選定したタイミングでは最適解の判断だったものも時間とともに変化していることを受け入れるハードルがあります -->
<!-- また、今まで支払った学習コスト・開発コストを無駄にしたくないという心理的ハードルもあります -->
<!-- 2つ目は現状維持バイアスです -->
<!-- 既に動いているプログラムに変更を加えることの費用対効果の判断は難しいです -->
<!-- また、現状が致命傷に至っているかを判断することも難しい点でしょう -->
<!-- 3つ目はゴール設定の難しさです -->
<!-- 新旧技術の共存による認知負荷、メンテナンスコストの増加、リソースの分散など、撤退戦を行う際には様々な要素を考慮する必要があります -->
<!-- フルリプレイスのように過去の資産を負債とともに全て切り離す、という判断をできることは稀有です -->
<!-- 多くの場合、局地的な変更（撤退戦）の繰り返しが現実的な選択肢となることでしょう -->

---
# マルチプラットフォーム、なぜ

- コードの共通化
  - ビジネスロジックの共通化
    - 永続化/FileIO
    - Network
    - ロジック/アルゴリズム
    - Hardware(Sensors, Bluetooth, NFC, WiFi, GPS)
  - UIの共通化
    - 画面遷移
    - アニメーション
    - ジェスチャー
- アーキテクチャの統一
  - 複数のプラットフォームでの実装方法の「揺れ」を防ぎたい

todo: image

**Interface(contract)**かつ**Implementation**の両方の性質を持つ

<!-- マルチプラットフォームの撤退戦について話す前に、技術的な観点におけるマルチプラットフォームの意義を整理しましょう -->
<!-- 私はマルチプラットフォーム技術にInterfaceかつImplementationの両面を担って欲しい、というふうに考えています -->
<!-- ビジネスロジックは言わずもがな、UIに関してもどのようなものを描画してほしいというInterfaceの側面と、実際にどのように描画するのか、のImplementationの両面を担って欲しいということです -->
<!-- マルチプラットフォーム技術におけるInterfaceはもちろん我々が行う実際の実装ですし、Implementationはマルチプラットフォーム技術が提供するレンダリングエンジンやPlatform APIの隠蔽を指すことになります -->
<!-- 大雑把にまとめてしまうとマルチプラットフォームを使いたいというのは、Platform APIを隠蔽し、単なるInterfaceのように扱いたいということだと考えています -->

---
# マルチプラットフォームの撤退戦

**Interfaceを意識したポイントを抑える**
**局所的な再配置可能範囲が重要**

- ビジネスロジック
  - UI非依存な呼び出し
- UI
  - 画面単位の適用
  - コンポーネント単位の適用
- Platform API呼び出しのブリッジの容易性
  - 3rd party libraryの取り込み

<!-- ではマルチプラットフォーム技術から撤退する、としたらどうでしょうか？ -->
<!-- 共通化の裏返しにはなりますが、マルチプラットフォーム技術はInterfaceとImplementationの境界を曖昧にして実装を行うことが可能です -->
<!-- それ故に局地的撤退戦を行うにはInterfaceを意識した3つの観点を抑える必要があります -->
<!-- UI非依存の呼び口、画面単位・コンポーネント単位の部分適用、Platform APIと外部ライブラリの取り込みやすさの3点です -->
<!-- マルチプラットフォーム技術から撤退する際はこれらを区切りとして局地的撤退戦を行うことになるかと思います -->

---
# Kotlin Multiplatform/Compose Multiplatform

- Compose Multiplatform for iOS is Stable as of 1.8.0 in May 2025

<!-- ではここまで話してきたネイティブらしさと撤退戦を踏まえてKMP/CMPを見てみましょう -->
<!-- Compose Multiplatform for iOSは2025年5月の1.8.0をもってStableとなりました -->
<!-- 先ほどまでの話を踏まえて, CMPがどのようにComposeというInterfaceを用いてUIを描画させているのかとそれを取り巻く環境を説明していきます -->

---
# Compose for iOS

todo: image

ComposeUIViewController: 
　- ComposeHostingViewControllerを返すEntryPoint
ComposeHostingViewController:
  - UIKit.UIViewController
  - LifecycleOwner（LifecycleはviewWillAppear,  UIApplication.sharedApplication.applicationStateなどを監視）
  - メインのComposableを描画するためのComposeViewを保持（rootView）
  - 画面回転中などのfadeを描画するためのUIKitComposeSceneLayersHolderを保持（UIKitComposeSceneLayersHolderもComposeViewとMetalViewを内部で保持して描画）
ComposeView:
  - UIKit.UIView
  - MetalViewとComposeSceneMediatorを保持
MetalView:
  - UIKit.UIView
  - CAMetalLayerを保持するMetalRedrawerを保持
  - skiko.MetalRedrawerがMetalを使って描画（元々の実装はskikoにあるがandroidx.compose.ui.windowパッケージにコピーされてる）
ComposeSceneMediator:
  - UserInteractionを受け取り、MetalViewの描画領域取得し、Composeに橋渡し

<!-- Compose Multiplatform for iOSはSkikoを用いて描画を行います -->
<!-- SkikoはSkiaのKotlin Bindingで、iOS向けにはKotlin/Nativeで実装されています -->
<!-- SkiaがMetal APIを介してGPUレンダリングを行うことで、UIが描画される仕組みです -->
<!-- 今は変わりましたがSkiaはFlutterの描画エンジンとしても使われていました -->
<!-- Compose Multiplatform 1.9.2でどのように描画しているのか構成要素を見ていきましょう -->
<!-- Swift/Obje-CからCompose Muitiplatformを呼び出す際のエントリーポイントがComposeUIViewControllerメソッドです -->
<!-- ComposeUIViewControllerメソッドはComposeHostingViewControllerを返却します -->
<!-- ComposeHostingViewControllerはUIViewControllerを親クラスとしており、Swift/Obj-Cから単なるUIViewControllerとして扱うことが可能です -->
<!-- ComposeHostingViewControllerは大きく2つの役割を持っています -->
<!-- 1つはLifecycleOwnerと自身のコールバック呼び出しによって、PlatformのライフサイクルをCompose側に橋渡しします -->
<!-- もう1つがComposeを描画するView、ComposeView、MetalViewの保持です -->
<!-- この2つはUIKitのUIViewです -->
<!-- ComposeViewがMetalViewを保持し、MetalViewがSkikoにMetalの描画範囲を渡すことでComposeの描画を実現しています -->
<!-- そして最後にComposeSceneMediatorです -->
<!-- ComposeSceneMediatorはUIKitを経由してユーザインタラクションとMetalViewの描画領域取得を橋渡しします -->
<!-- ユーザーが画面をタップしたり、スワイプしたりすると、ComposeSceneMediatorがそのイベントを受け取り、Composeの世界にイベントが来たことを通知します -->
<!-- このような登場人物によってComposeMultiplatformがUIKitに描画しているわけです -->
<!-- ところどころUIKitのViewControllerやUIViewであるという話がでましたが、これらはKotlin/NativeでPlatform APIを呼ぶ形で実装されています -->
<!-- ComposeというUIフレームワークがinterfaceに徹し、Skikoがimplementationを担う形で役割分担された実装になっているわけです -->
<!-- Kotlin/NativeでPlatform APIを用いつつ、境界を意識した実装がなされているよい実例と言えるでしょう -->

---
# Kotlin Multiplatform Mobile -> KMP Plugin

todo: plugin image

<!-- 開発環境にも進展がありました -->
<!-- Android/iOS双方の開発をスムーズに行うために、以前はKMMプラグインとしてIDEプラグインが提供されていました -->
<!-- Compose for iOSがStableになったことに合わせて、KMPプラグインに進化しました -->

---
# Swift on Android Studio

- Swift周りのIDEサポートが強化
- Swift Package Managerの認識
- コードジャンプ/補完、OK（3rd party不可）

todo: image

<!-- KMPプラグインになり、Swift/SPMサポートが強化されました -->
<!-- また、AppleのFrameworkの場合はAndorid Studio上でそのまま参照できるようになりました -->
<!-- コードジャンプや補完も効きます -->
<!-- ただし現状、追加でimportした3rd partyのライブラリなどはコードジャンプが効きません -->
<!-- この辺りは今後機能が追加されることに期待しましょう -->

---
# KMP × Xcode

- モノリポ KMPプロジェクトのXcode開発体験向上
  - unresolvedなKotlin/Native実装をしていた際にXcode上でKotlinコードのエラー箇所を表示
  - Kotlin側の実装が原因でクラッシュした場合にXcode上でKotlinコードの実行箇所を表示

todo: image

<!-- Xcode上での開発体験も向上しています -->
<!-- unresolvedなKotlin/Native実装をしていた際にXcode上でKotlinコードのエラー箇所を表示してくれるようになりました -->
<!-- また、Kotlin側の実装が原因でクラッシュした場合にもXcode上でKotlinコードの実行箇所を表示してくれるようになりました -->

---
# Skikoは偉大だけど...

- Compose MultiplatformはPlatform APIを直接呼び出していない...が
- Kotlin/Nativeであれば以下のことを無難にこなせる（もちろんハードルもある）
  1. Platform APIの呼び出し
  2. 局所的な適用
  3. 3rd party libraryの取り込み

<!-- Compose for iOSがstableになるのに合わせて開発環境含め、様々な改善が行われています -->
<!-- しかしCompose for iOSはSkikoを介してGPUレンダリングを行っています -->
<!-- もしSkiaが適さない、局地的撤退戦が必要になった際にどのような手段がとれるか考えてみたいと思います -->
<!-- ここではComposeMultiplatformやSkikoがしているようにKotlin/NativeでPlatform APIを呼び出すことにしましょう -->
<!-- Interfaceとして切り出しきれず、Platformの事情が漏れ出しそうなタイミングでもKotlin/Nativeであれば、Platform APIの呼び出し、局所的な適用、3rd party libraryの取り込みが無難にこなせます -->
<!-- 具体的に3つの実装例を通じて、どこまでできるのかというのを紹介します -->

---
# Kotlin/Native Power💪

Case1. Platform API - NSURLSession
Case2. UI - MapKit
Case3. Interop - Alamofire

<!-- NSURLSession, MapKit, Alamofireの3つの例を通してPlatform APIの呼び出し、外部ライブラリの取り込み方を紹介します -->
<!-- ブリッジなしでここまで実装できる、Kotlin/Nativeをフォールバックとできるというのが伝わるかと思います -->

---
# Case.1 Platform API: NSURLSession

| Darwin | Java |
| --- | --- |
| Foundation.NSURL | java.net.URL |
| Foundation.NSURLRequest | - |
| Foundation.NSURLSession | java.net.HttpURLConnection |

<!-- まずはNSURLSessionです -->
<!-- Javaの標準APIであるjava.net.URLやjava.net.HttpURLConnectionと似たようなものと考えてもらえればよいです -->

---
# Case.1 Platform API: NSURLSession

```swift
public func swift() {
    let url = URL.init(string: "https://2025.kotlinfest.dev/")!
    let request = URLRequest.init(url: url)
    let task = URLSession.shared.dataTask(with: request) { (data, response, error) in
        // do something
    }
    task.resume()
}
```

```kotlin
fun kotlin() {
    val url = NSURL.URLWithString("https://2025.kotlinfest.dev/")!!
    val request = NSURLRequest.requestWithURL(url)
    val task = NSURLSession.sharedSession.dataTaskWithRequest(request) { data, response, error ->
        // do something
    }
    task.resume()
}
```

<!-- Swiftの実装とKotlin/Nativeの実装を比較してみましょう -->
<!-- SwiftではNS-prefixが付与されないので適宜読み替えてください -->
<!-- 実装は非常にシンプルです -->
<!-- NSURL、NSURLRequest、NSURLSession、resumeという処理順になっています -->
<!-- Kotlin/Nativeでも全く同じ流れの実装になっています -->
<!-- KMPのネットワークライブラリのデファクトスタンダードであるKtorも内部で同様の実装がなされています -->

---
# Case.2 UI: MapKit

todo: image

<!-- お次はUI関連の実装をKotlin/Nativeだけで行ってみます -->
<!-- 題材にするのはMapKitです -->
<!-- MapKitは地図関連のUIを提供するフレームワークです -->

---
# Case.2 UI: MapKit

todo: image

```swift
class SwiftMapKitViewController: UIViewController {

    private let mapView = MKMapView()

    override func viewDidLoad() {
        super.viewDidLoad()
        view.addSubview(mapView)
        mapView.frame = view.bounds

        let coordinate = CLLocationCoordinate2D(latitude: 55.638115628373896, longitude: 12.578820724863316)
        let region = MKCoordinateRegion(
            center: coordinate,
            latitudinalMeters: 500,
            longitudinalMeters: 500
        )
        mapView.setRegion(region, animated: false)

        let annotation = MKPointAnnotation()
        annotation.coordinate = coordinate
        annotation.title = "KotlinConf 2025"
        mapView.addAnnotation(annotation)
    }
}
```

<!-- まずはSwiftによる実装です -->
<!-- MapKitのViewであるMKMapViewのインスタンスを保持したViewControllerでviewDidLoad時に地図を表示するための設定を行っています -->
<!-- Swiftにはstruct向けのconvenience initが用意されているため、特に意識せずにcoordinateやregionを設定していきます -->
<!-- 特別なことは何もしていません -->

---
# Case.2 UI: MapKit

todo: image

```kotlin
fun call(): UIViewController = KotlinMapKitViewController()
fun call(coder: NSCoder): UIViewController = KotlinMapKitViewController(coder)
fun call(nibName: String? = null, bundle: NSBundle? = null): UIViewController = KotlinMapKitViewController(nibName, bundle)

class KotlinMapKitViewController : UIViewController {

    @OverrideInit
    constructor() : super(nibName = null, bundle = null)

    @OverrideInit
    constructor(coder: NSCoder) : super(coder)

    @OverrideInit
    constructor(nibName: String?, bundle: NSBundle?) : super(nibName, bundle)

    private val mapView: MKMapView by lazy { MKMapView() }

    override fun viewDidLoad() {
        super.viewDidLoad()
        view.addSubview(mapView)
        mapView.setFrame(view.bounds)

        val coordinate = CLLocationCoordinate2DMake(35.65809647415691, 139.70886357457454)
        val region = MKCoordinateRegionMakeWithDistance(coordinate, 500.0, 500.0)
        mapView.setRegion(region, animated = false)

        val annotation = MKPointAnnotation().apply {
            setCoordinate(coordinate)
            setTitle("Kotlin Fest 2025")
        }
        mapView.addAnnotation(annotation)
    }
}
```

<!-- 次にKotlin/Nativeでの実装です -->
<!-- なんでそんな実装になってしまうの？という箇所もあればSwiftとほぼ同じような実装になっている箇所があることがわかるかと思います -->

---
# Case.2 UI: MapKit

todo: image

```kotlin
// ommit
```

<!-- まずは同じような実装になっている箇所から確認していきましょう -->
<!-- MapKitのViewであるMKMapViewのインスタンスを保持したViewControllerでviewDidLoad時に地図を表示するための設定を行っています -->
<!-- NSURLSessionのときと同様、大枠の処理の流れは同じです -->
<!-- 次になんでそうなっちゃうの？という実装を見ていきましょう -->
<!-- 1つずつ簡単に説明していきます -->

---
# Case.2 UI: MapKit

todo: image

```kotlin
fun call(): UIViewController = KotlinMapKitViewController()
fun call(coder: NSCoder): UIViewController = KotlinMapKitViewController(coder)
fun call(nibName: String? = null, bundle: NSBundle? = null): UIViewController = KotlinMapKitViewController(nibName, bundle)

class KotlinMapKitViewController : UIViewController {}
```

https://kotlinlang.org/docs/native-objc-interop.html#unsupported
```header
__attribute__((unavailable("Kotlin subclass of Objective-C class can't be imported")))
__attribute__((swift_name("KotlinMapKitViewController")))
@interface KFSKotlinMapKitViewController : NSObject
@end
```

<!-- 1つ目はコンストラクタを呼ばずにViewControllerを生成している関数を用意している点です -->
<!-- 通常であればUIViewControllerのサブクラスのコンストラクタを直接呼ぶことでViewControllerのインスタンスを生成すればよいところ、トップレベルファンクションを経由してインスタンスの生成を行っています -->
<!-- これはKotlin/NativeがKotlinで実装したObj-Cのサブクラスをエクスポートできないためです -->
<!-- フレームワークのヘッダーにはKotlin subclass of Objective-C class can't be importedと記載され、Obj-C/Swiftから参照することができません -->
<!-- これはCompose for iOSのComposeUIViewController関数も同様の理由です -->
<!-- サブクラスを公開したい場合は、このような回避が必要ですがKotlin/Native内でのみ、使用する場合は必要のない工夫です -->
<!-- また、Obj-CのprotocolをKotlin/Nativeで準拠する場合もこの制限はありません -->
<!-- Kotlin/Nativeのswift exportなどの機能拡充と共にサポートが期待される機能です -->

---
# Case.2 UI: MapKit

todo: image

```kotlin
class KotlinMapKitViewController : UIViewController {
    @OverrideInit
    constructor() : super(nibName = null, bundle = null)

    @OverrideInit
    constructor(coder: NSCoder) : super(coder)

    @OverrideInit
    constructor(nibName: String?, bundle: NSBundle?) : super(nibName, bundle)
}
```

https://kotlinlang.org/docs/native-objc-interop.html#subclassing-swift-objective-c-classes-and-protocols-from-kotlin

<!-- 次に目につく点はコンストラクターです -->
<!-- 普段のKotlinでクラスを継承する実装を行う際はプライマリーコンストラクタを定義し、セカンダリーコンストラクタではプライマリーコンストラクを呼ぶ、というような実装になることが多いかと思います -->
<!-- ところが今回の親クラスのUIViewControllerはNSCoderを要求するイニシャライザとnibを要求するイニシャライザの異なる型のイニシャライザを持っています -->
<!-- そのためコンストラクタの引数名と型を元のイニシャライザに合わせ、プライマリーコンストラクタを呼ばす親のコンストラクターを呼ぶ実装にする必要があります -->
<!-- 特殊な形で実装する必要があるため、OverrideInitアノテーションを付与しなければなりません -->

---
# Case.2 UI: MapKit

todo: image

```swift
class SwiftMapKitViewController: UIViewController {
    override func viewDidLoad() {
        let coordinate = CLLocationCoordinate2D(latitude: 55.638115628373896, longitude: 12.578820724863316)
        let region = MKCoordinateRegion(center: coordinate, latitudinalMeters: 500, longitudinalMeters: 500)
    }
}
```

```kotlin
class KotlinMapKitViewController : UIViewController {
    override fun viewDidLoad() {
      val coordinate = CLLocationCoordinate2DMake(35.65809647415691, 139.70886357457454)
      val region = MKCoordinateRegionMakeWithDistance(coordinate, 500.0, 500.0)
    }
}
```

<!-- 最後に目につく点はStructの初期化です -->
<!-- 地図の座標を表すCLLocationCoordinate2DはObjective-Cのstructです -->
<!-- Swiftからは通常のSwiftのStructと同様に扱えますがKotlin/Nativeの場合はいくつかパターンがあります -->

---
# Case.2 UI: MapKit

todo: image

```kotlin
fun pointer() {
  val coordinate = kotlinx.cinterop.cValue<CLLocationCoordinate2D> {
    latitude = 35.65809647415691
    longitude = 139.70886357457454
  }
}

fun error() {
  memScoped {
    val error = alloc<ObjCObjectVar<NSError?>>()

    // Some Objective-C API call that takes an NSError** parameter
    // execute(...., error.ptr)

    // if (error.value != null) handle error
    error.value
  }
}
```

<!-- structを返却するヘルパー関数がObj-C用意されている場合はヘルパー関数を呼び出せばよいですが、提供されていない場合はポインタを駆使して生成します -->
<!-- その際はKotlin/Nativeが用意しているcValueやmemScopedといったポインタ系の便利関数を用いて実装することになります -->
<!-- Obj-Cにはエラーが発生した際は渡されたポインタにエラーを詰めて処理を終了するAPIがちらほらあります -->
<!-- その際もKotlin/Nativeが用意している便利関数を用いて実装することになります -->
<!-- 見慣れない記述はあれど、UIKitなど各種Platform APIを呼び出す際も、そのままKotlinで実装できるということがわかっていただけたのではないかなと思います -->

---
# Case.3 Interop: Alamofire

- Alamofireをつかってみる

<!-- 最後の実例としてAlamofireを取り込む例を紹介します -->
<!-- Alamofireはandroidで言うところのOkHttpで、InterceptorやAuhenticatorなどNSURLSessionを便利かつ簡単に扱えるようにしてくれるライブラリです -->
<!-- Kotlin/Nativeには同じ役割を担うKtorがあるのでほぼほぼ不要ではありますが取り込んでみます -->

---
# Case.3 Interop: Alamofire

- Obj-C with Cinterop
  - Directly or via CocoaPods or Carthage or SPM(Scipio)

<!-- Kotlin/Nativeで外部ライブラリを取り込む際はCinteropを使用します -->
<!-- 公式では自前でヘッダーファイルを用意するかCocoaPods Gradle Pluginを使って取り込む方法が記載されています -->
<!-- ただ、CocoaPodsはRead‑Onlyになることがアナウンスされていることに加えiOSのライブラリ管理のがデファクトスタンダードはSPMです -->
<!-- ヘッダーファイルとバイナリのセット、つまりXCFrameworkが用意できれば取り込めるので今回はSPMの依存をXCFrameworkに書き出してくれるScipioを使って準備工程を行います -->

---
# Case.3 Interop: Alamofire

- Scipio
  - SPM dependency -> XCFramework
  - Local Package support

<!--ScipioはSPMで管理されている依存をXCFrameworkとして書き出すビルドツールです -->
<!-- 大規模プロジェクトにおいてキャッシュを効率よく管理し、依存関係の解決の手間を減らすために作られました -->
<!-- 作者はこのあと16:20からfunでSwift Exportについてトークをしてくださる、giginetさんです -->

---
# Case.3 Interop: Alamofire

```swift:Package.swift
// swift-tools-version: 6.0
// The swift-tools-version declares the minimum version of Swift required to build this package.

import PackageDescription

let package = Package(
    name: "InteropDependencies",
    platforms: [
        // Specify platforms to build
        .iOS(.v18),
    ],
    products: [
        .library(
            name: "ObjCInterop",
            targets: ["ObjCInterop"])
    ],
    dependencies: [
        // Add dependencies
        .package(url: "https://github.com/Alamofire/Alamofire.git", exact: "5.10.2"),
    ],
    targets: [
        .target(
            name: "ObjCInterop",
            dependencies: [
                // List all dependencies to build
                .product(name: "Alamofire", package: "Alamofire"),
            ],
            path: "Sources"
        ),
    ]
)
```

<!-- 前準備が整ったのでまずはSPMとScipioを用いてXCFramworkを作成します -->
<!-- プロジェクトにPackage.swiftファイルを配置し、取り込みたいライブラリの依存を定義します -->
<!-- 基本は通常のSPMと変わりませんが取り込んだ依存を書き出すために、ブランクのモジュールでもよいので、productとtargetを設定する必要があります -->
<!-- あとはscipioのコマンドを実行するとScipioがSPMの依存解決とxcodebuildコマンドを使ったXCFrameworkの作成を行ってくれます -->

---
# Case.3 Interop: Alamofire

- https://kotlinlang.org/docs/native-definition-file.html

<!-- 次はCinteropの設定を行います -->
<!-- Cinteropの設定ステップは2つです -->
<!-- 1つはどのような取り込みを行うかを記載するDefinition fileの準備です -->
<!-- もう1つはGradleでのCinterop設定です -->

---
# Case.3 Interop: Alamofire

- `src/nativeInterop/cinterop/<interop-name>.def`に配置する
- https://kotlinlang.org/docs/native-definition-file.html

https://github.com/touchlab/CrashKiOS/blob/a883376c6940780cb034554d2f16b46244ce37e0/crashlytics/src/nativeInterop/cinterop/crashlytics.def

<!-- Definition fileにはKotlinがどのようにバインディングを生成するのかの設定を記載します -->
<!-- linker path上のどのModuleを取り込むのか、どのようなパッケージ名としてバインディングを生成するのかなどです -->
<!-- 取り込むヘッダーファイルをパスで指定したり、直接Obj-Cのコードを記載することも可能です -->

---
# Case.3 Interop: Alamofire

- `src/nativeInterop/cinterop/<interop-name>.def`に配置する
- https://kotlinlang.org/docs/native-definition-file.html

```kotlin
kotlin {
    listOf(iosArm64(), iosSimulatorArm64()).forEach { iosTarget ->
        iosTarget.compilations.named("main") {
            cinterops.register("Alamofire") {
                fun headerPath(target: KonanTarget): String {
                    return layout.projectDirectory
                        .dir("path to scipio output directory")
                        .dir("XCFrameworks")
                        .dir("Alamofire.xcframework")
                        .dir(if (target is KonanTarget.IOS_ARM64) "ios-arm64" else "ios-arm64_x86_64-simulator")
                        .asFile
                        .path
                }

                compilerOpts(
                    listOf(
                        "-framework",
                        "Alamofire",
                        "-F${headerPath(iosTarget.konanTarget)}",
                        "-rpath",
                        headerPath(iosTarget.konanTarget),
                        "-ObjC",
                    )
                )

                extraOpts += listOf("-compiler-option", "-fmodules")
            }
        }
    }
}
```

<!-- build.gradleではlinker optionに渡すframeworkのヘッダーのパスを設定をします -->
<!-- XCFrameworkに含まれるヘッダーのパスはtargetにより異なるのでKonanTargetを見てパスを差し替える必要があります -->
<!-- ここまで設定し、Gradle Syncを行うとKotlin/Native用のバインデングが生成されます -->
<!-- バインディング生成後、Android Studio上で補完が効く状態でKotlin/Nativeの実装を行うことが可能になります -->

---
# Case.3 Interop: Alamofire

- 実行するとヘッダーファイルの中身がほぼ空
- AlamofireはSwift向けのライブラリなのでObjC Headerをexportしていない
- Swift向けライブラリを取り込むにはラッパー実装が必要

<!-- Cinteropの設定を行い、無事にAlamofireがKotlin/Nativeに取り込めたのですが使えるメソッドがありません -->
<!-- これはAlamofireがSwift向けのライブラリであり、Obj-Cヘッダーが出力されるような実装になっていないためです -->
<!-- 周辺ツールの状況が数年前と異なり、Obj-Cヘッダーを出力するためのラッパー実装を非常に簡単に行えるようになっているのでサクッと実装を行っていきます -->

---
# Case.3 Interop: Alamofire

// swift-tools-version: 6.0
// The swift-tools-version declares the minimum version of Swift required to build this package.

import PackageDescription

let package = Package(
    name: "InteropDependencies",
    platforms: [
        // Specify platforms to build
        .iOS(.v18),
    ],
    products: [
        .library(
            name: "ObjCInterop",
            targets: ["ObjCInterop"])
    ],
    dependencies: [
        // Add dependencies
        .package(url: "https://github.com/Alamofire/Alamofire.git", exact: "5.10.2"),
    ],
    targets: [
        .target(
            name: "ObjCInterop",
            dependencies: [
                // List all dependencies to build
                .product(name: "Alamofire", package: "Alamofire"),
            ],
            path: "Sources"
        ),
    ]
)
```

CocoaPods/Carthage + Xcode -> ローカルxcodeprojが必要
SPM + Xcode -> XCFramework吐き出しが煩雑
KMP Plugin + Scipio -> Android Studio上で大部分が完結(完璧ではないがかなり楽)

<!-- 今までKotlin/Native用にラッパー実装を行い、Obj-Cヘッダーを出力するには煩雑な準備が必要でした -->
<!-- CocoaPodsやCarthageを使用している場合、外部ライブラリへの依存を持ったxcodeprojectを作成した上でXCFrameworkを生成するようにしなければなりません -->
<!-- Xcode、ターミナル、Android Studioを行ったり来たりしていました -->
<!-- SPMとXcodeを用いてラッパー実装を行う際は、XCFrameworkの書き出しに多少手間がかかっていました -->
<!-- 今回Scipioを採用したのはKMPプラグインがSPMプロジェクトを認識する、かつScipioがSPMからXCFrameworkの生成を簡単に行ってくれるよためです -->
<!-- SPMに外部ライブラリへの依存を持つターゲットを追加し、ラッパー実装を行うだけでKotlin/Nativeに取り込む準備が完了します -->
<!-- 現状、KMPプラグインは外部依存の参照が効かないため完全にXcodeをやめることはできませんが、以前に比べて格段に開発がしやすくなりました -->

---
# Case.3 Interop: Alamofire

```swift:Package.swift
let package = Package(
    // ...ommit
    targets: [
        .target(
            name: "ObjCInterop",
            dependencies: [
                // List all dependencies to build
                .product(name: "Alamofire", package: "Alamofire"),
            ],
            path: "Sources"
        ),
    ]
)
```

```swift
@objc public class AlamofireObjC: NSObject {
    @objc public static func makeRequest(urlString: String, completion: @escaping @Sendable (String?) -> Void) {
        AF.request(urlString).responseString(queue: .global()) { response in
            switch response.result {
            case .success(let value):
                completion(value)
            case .failure(_):
                completion(nil)
            }
        }
    }
}
```

```kotlin
fun call(urlString: String, completion: (String?) -> Unit) {
    AlamofireObjC.makeRequestWithUrlString("https://2025.kotlinfest.dev/") {
        if (it != null) {
          Logger.debug("Response: $it")
        } else {
          Logger.debug("Response is null or error")
        }
    }
}
```

<!-- Package.swiftでtargetに設定しているモジュールにAlmofireのメソッドを呼び出すラッパー実装を配置し、scipioでXCFrameworkを生成します -->
<!-- あとはCinterop設定をbuild.gradleに行えばラッパー実装はおしまいです -->
<!-- これでKotlin/NativeからSwift向けのIFしかないライブラリを呼び出すことが可能になりました -->

---
# Kotlin/Native、どう？

- Kotlin/NativeだけでPlatform APIの呼び出し、局所的な再配置、3rd party libraryの取り込みが無難にこなせる
- マルチプラットフォーム技術のフォールバック先としてKotlin/Nativeは非常に安心感のある選択肢

<!-- 実装レベルで見てみるとより一層Kotlin/Nativeだけで実装ができそうな雰囲気がしませんか？ -->
<!-- マルチプラットフォーム技術をInterfaceとImplmentationの両面で見た際に、Kotlin/NativeであればImplementationもそれなりに無茶ができるため、フォールバックが効きやすいというのが伝われば幸いです -->

---
# Kotlin/Nativeも銀の弾丸ではない

1. Swift Frameworkを呼び出せない
  - 取り込むにはラッパー実装を行い, ObjC Headerを生成する必要がある
  - ラッパー実装の難度は大幅に下がっているが手間はかかる
  - **直接APIを呼べる**という旨みが薄れる
2. ObjCのない/非推奨として拡張されなくなったPlatform API/Frameworkがある
  - CryptoKit, SwiftUI, Combine
3. Kotlin/Nativeの機能制限
  - Obj-CのサブクラスをExportできないなど言語機能的な制約
  - エラーの伝播が煩雑

-> Swift exportなど新しい仕組みの準備がどんどん進んでいるのでウルトラC的に解決する可能性がある

<!-- ではKotlin/Nativeは銀の弾丸かというとそういうわけでもありません -->
<!-- KMPプラグイン、SPM、Scipioなど周辺の開発環境の改善により日増しに開発が楽になっていますがObj-CのサブクラスをExportできないなど言語機能的な制約も含め、遠回りが必要な場面もあります -->
<!-- Swiftのみの提供を行っているPlatform API/Frameworkや、Obj-C側はAPIが少ないPlatform API/Frameworkも増えてきました -->
<!-- Kotlin/NativeでiOSアプリを作る際はこれらを常にリスクとして認識しておく必要があります -->

---
# Case.? KMP/CMPをやめるとき

- KMP実装部分をSwift/Kotlinに置き換える
  -> UI以外 -> AIにSwiftへの変換を依頼 大体良い精度で吐き出してくれる
  - androidはそのままandroid実装として資産になる

- ネイティブ実装が直接触っている箇所から置き換えよう
- 置き換える際のハードルが上がらないように適切なレイヤーでinterfaceを区切っておこう
- もし実装が綺麗に区切られないときも焦らなくて大丈夫 Kotlin/Nativeは割と無茶できる

<!-- さいごにKMP/CMPをやめ、ネイティブらしいアプリになるように撤退戦をする場合はどのような手順で撤退することになるか考えてみます -->
<!-- KMP実装部分をSwiftに置き換えていくことを想定しましょう -->
<!-- android側の実装はそのままandroidで使い続けることができます -->
<!-- 実装が資産としてロスになる部分が少ないのはKMP/CMPの大きな強みです -->
<!-- ネイティブらしさはUIのパフォーマンスと表現に強い影響を受けます -->
<!-- なるべくネイティブ側の実装が直接触っているUIに近いレイヤーから少しずつ置き換えを行なっていけるようなKMP/CMPの設計・実装を行わないといけません -->
<!-- もし実装が綺麗に区切られない場合も焦らなくて大丈夫です -->
<!-- Kotlin/Nativeはちょっとした無茶な実装を行うことが可能です -->
<!-- 実装の区切れ/レイヤー単位で順次実装を置き換えていきましょう -->
<!-- もし、私がKMP/CMPから撤退するのであればそのように考えます -->

---
# Key Takeaways

- モバイルアプリにおけるユーザー体験のあと一歩を考慮した技術選定
  - ブリッジなしでどれぐらいPlatform APIを呼び出せるか
  - 外部実装（ライブラリ）をどれぐらい簡潔に取り込めるか
  - 部分適用がどれぐらい容易か
- 領域の区切れを意識した技術選定はどの分野でも役立つはず
  - 撤退戦を意識して選ぶと自ずと領域の区切れが見えてくる
- 撤退戦を考慮して選ぶためにはそのプラットフォームを知る必要がある
  - マルチプラットフォーム技術はプラットフォームの知識を要求しない技術ではない
- ここまで無茶ができるKotlin/Nativeは無難にいいぞ
  - ただなんでもかんでもKotlin/Nativeでやればいいわけではないのは言わずもがな

<!-- 最後のまとめです -->
<!-- 本セッションでは撤退戦を事前に想定した技術選定の重要さを取り扱いました -->
<!-- ネイティブらしいアプリにするべく撤退戦を行う際は領域の区切りを意識した実装・設計・技術選定になっている必要があります -->
<!-- マルチプラットフォーム技術を導入する際もinterfaceとimplementationの区切りを意識し、設計・実装を行いましょう -->
<!-- Kotlin/NativeはPlatform APIを直接呼び出せる素晴らしいツールです -->
<!-- interfaceとimplementationが上手に区切れないとき、真価を発揮してくれるでしょう -->

---
# EOF
