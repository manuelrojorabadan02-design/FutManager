import portraitSheet from '../assets/player-portraits.png';
import { getPortraitClass } from '../utils/playerVisuals.js';

export default function PlayerPortrait({ player, className }) {
  const photoUrl = String(player?.fotoUrl || '').trim();
  const hasPhoto = Boolean(photoUrl);

  return (
    <div className={`${className} ${hasPhoto ? 'portrait-real' : getPortraitClass(player)}`} aria-hidden="true">
      <img className="portrait-image" src={hasPhoto ? photoUrl : portraitSheet} alt="" />
    </div>
  );
}
