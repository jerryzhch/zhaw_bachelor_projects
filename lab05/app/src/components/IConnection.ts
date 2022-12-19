export interface IConnection {
  lineType: ILineType;
  lineName: string;
  departureTime: string;
  arrivalTime: string;
  estimatedReliability: number;
  usability: IWagonInfo[];
}

interface IWagonInfo {
  wagonNumber: number;
  isFirstClase: boolean;
  isSecondClass: boolean;
  usageLevel: number;
}

interface ILineType {}
